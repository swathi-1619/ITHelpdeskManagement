
package com.helpdesk.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.helpdesk.dto.AssignTicketDTO;
import com.helpdesk.dto.EmployeeDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.entity.Role;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.entity.Tickets;
import com.helpdesk.entity.Users;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UsersRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminService {

    UsersRepository usersRepo;
    TicketRepository ticketRepo;
    
    public AdminService(UsersRepository usersRepo, TicketRepository ticketRepo) {
        this.usersRepo = usersRepo;
        this.ticketRepo = ticketRepo;
    }

    public List<EmployeeDTO> getAllEmployees() {

        List<Users> employees = usersRepo.findByRole(Role.EMPLOYEE);

        List<EmployeeDTO> employeeList = new ArrayList<>();

        for (Users user : employees) {

            EmployeeDTO dto = new EmployeeDTO(
                user.getUserId(),
                user.getFullName(),
                user.getUsername(),
                user.getEmail(),
                user.getDepartment(),
                user.getPhoneNumber()
            );

            employeeList.add(dto);
        }

        return employeeList;
    }
    

    public List<EmployeeDTO> getAllEngineers() {

    	List<Users> engineers = usersRepo.findByRole(Role.ENGINEER);

    	List<EmployeeDTO> engineerList = new ArrayList<>();

    	for (Users user : engineers) {

    		EmployeeDTO dto = new EmployeeDTO(
    			user.getUserId(),
    			user.getFullName(),
    			user.getUsername(),
    			user.getEmail(),
    			user.getDepartment(),
    			user.getPhoneNumber()
    		);

    		engineerList.add(dto);
    	}

    	return engineerList;
    	}
    	
    
    @Transactional(readOnly = true)
    public List<TicketResponseDTO> getAllTickets() {

        // Step 1: Get all tickets from database
        List<Tickets> tickets = ticketRepo.findAll();

        // Step 2: Create an empty DTO list
        List<TicketResponseDTO> ticketList = new ArrayList<>();

        // Step 3: Process each ticket using for loop
        for (Tickets ticket : tickets) {

            // Get employee name
            String employeeName = null;

            if (ticket.getEmployee() != null) {
                employeeName = ticket.getEmployee().getFullName();
            }

            // Get engineer name
            String engineerName = null;

            if (ticket.getAssignedEngineer() != null) {
                engineerName = ticket.getAssignedEngineer().getFullName();
            }

            // Create DTO object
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

            // Add DTO object to list
            ticketList.add(dto);
        }

        // Step 4: Return all DTO objects
        return ticketList;
    }
    
    public String assignTicket(AssignTicketDTO dto) {

        // Step 1: Find ticket using ticket ID
        Tickets ticket = ticketRepo.findById(dto.getTicketId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"));

        // Step 2: Find engineer using engineer ID
        Users engineer = usersRepo.findById(dto.getEngineerId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Engineer not found"));

        // Step 3: Check whether the user is an engineer
        if (engineer.getRole() != Role.ENGINEER) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Selected user is not an engineer");
        }

        // Step 4: Check ticket status
        if (ticket.getStatus() != TicketStatus.OPEN) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Only OPEN tickets can be assigned");
        }

        // Step 5: Assign engineer
        ticket.setAssignedEngineer(engineer);

        // Step 6: Change ticket status
        ticket.setStatus(TicketStatus.ASSIGNED);

        // Step 7: Save updated ticket
        ticketRepo.save(ticket);

        return "Ticket assigned successfully to " + engineer.getFullName();
    }
    
    
    public List<TicketResponseDTO> getNotifiedTickets() {

        List<Tickets> tickets =
                ticketRepo.findByAdminNotifiedTrueAndStatus(TicketStatus.RESOLVED);

        List<TicketResponseDTO> responseList = new ArrayList<>();

        for (Tickets ticket : tickets) {

            TicketResponseDTO dto = new TicketResponseDTO();

            dto.setTicketId(ticket.getTicketId());
            dto.setEmployeeName(ticket.getEmployee().getFullName());
            dto.setTitle(ticket.getTitle());
            dto.setDescription(ticket.getDescription());
            dto.setCategory(ticket.getCategory());
            dto.setPriority(ticket.getPriority());
            dto.setStatus(ticket.getStatus());

            if (ticket.getAssignedEngineer() != null) {
                dto.setEngineerName(ticket.getAssignedEngineer().getFullName());
            }

            dto.setResolution(ticket.getResolution());
            dto.setCreatedAt(ticket.getCreatedAt());
            dto.setUpdatedAt(ticket.getUpdatedAt());

            responseList.add(dto);
        }

        return responseList;
    }
    
    
    public String closeTicket(int ticketId) {

        Tickets ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"));

        if (ticket.getStatus() != TicketStatus.RESOLVED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only resolved tickets can be closed");
        }

        if (!ticket.isAdminNotified()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Employee has not notified Admin");
        }

        ticket.setStatus(TicketStatus.CLOSED);

        ticketRepo.save(ticket);

        return "Ticket closed successfully. Ticket ID: " + ticketId;
    }
}
