package com.helpdesk.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.helpdesk.dto.CreateTicketDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.entity.Tickets;
import com.helpdesk.entity.Users;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UsersRepository;

@Service
public class EmployeeService {

    private final TicketRepository ticketRepo;
    private final UsersRepository usersRepo;

    public EmployeeService(TicketRepository ticketRepo,
            UsersRepository usersRepo) {
        this.ticketRepo = ticketRepo;
        this.usersRepo = usersRepo;
    }

    public String createTicket(int employeeId, CreateTicketDTO dto) {

        // Find employee from database
        Users employee = usersRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Check employee role
        if (employee.getRole().name().equals("EMPLOYEE") == false) {
            throw new RuntimeException("Only employees can create tickets");
        }

        // Create new ticket object
        Tickets ticket = new Tickets();

        ticket.setEmployee(employee);
        ticket.setTitle(dto.getTitle());
        ticket.setDescription(dto.getDescription());
        ticket.setCategory(dto.getCategory());
        ticket.setPriority(dto.getPriority());

        // Set initial status
        ticket.setStatus(TicketStatus.OPEN);

        // Save ticket
        ticketRepo.save(ticket);

        return "Ticket created successfully. Ticket ID: " + ticket.getTicketId();
    }
    
    
    public List<TicketResponseDTO> getMyTickets(int employeeId) {

        // Find all tickets created by this employee
        List<Tickets> tickets =
                ticketRepo.findByEmployee_UserId(employeeId);

        List<TicketResponseDTO> ticketList = new ArrayList<>();

        // Convert Tickets entity into DTO
        for (Tickets ticket : tickets) {

            String employeeName = null;

            if (ticket.getEmployee() != null) {
                employeeName = ticket.getEmployee().getFullName();
            }

            String engineerName = null;

            if (ticket.getAssignedEngineer() != null) {
                engineerName = ticket.getAssignedEngineer().getFullName();
            }

            TicketResponseDTO dto = new TicketResponseDTO(
                    ticket.getTicketId(),
                    employeeName,
                    ticket.getTitle(),
                    ticket.getDescription(),
                    ticket.getCategory(),
                    ticket.getPriority(),
                    ticket.getStatus(),
                    engineerName,
                    ticket.getResolution(),
                    ticket.getCreatedAt(),
                    ticket.getUpdatedAt()
            );

            ticketList.add(dto);
        }

        return ticketList;
    }
    
    
    public TicketResponseDTO getTicketStatus(int ticketId, int employeeId) {

        // Find ticket by ID
        Tickets ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"));

        // Check ticket ownership
        if (ticket.getEmployee() == null ||
                ticket.getEmployee().getUserId() != employeeId) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Ticket not found");
        }

        String employeeName = ticket.getEmployee().getFullName();

        String engineerName = null;

        if (ticket.getAssignedEngineer() != null) {
            engineerName = ticket.getAssignedEngineer().getFullName();
        }

        TicketResponseDTO dto = new TicketResponseDTO(
                ticket.getTicketId(),
                employeeName,
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getCategory(),
                ticket.getPriority(),
                ticket.getStatus(),
                engineerName,
                ticket.getResolution(),
                ticket.getCreatedAt(),
                ticket.getUpdatedAt()
        );

        return dto;
    }
    
    
    public String notifyAdmin(int ticketId, int employeeId) {

        Tickets ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"));

        // Check ticket ownership
        if (ticket.getEmployee().getUserId() != employeeId) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Ticket not found");
        }

        // Check ticket status
        if (ticket.getStatus() != TicketStatus.RESOLVED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only resolved tickets can be notified to Admin");
        }

        // Check duplicate notification
        if (ticket.isAdminNotified()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Admin has already been notified");
        }

        // Notify Admin
        ticket.setAdminNotified(true);
        ticketRepo.save(ticket);

        return "Admin notified successfully for Ticket ID: " + ticketId;
    }
}