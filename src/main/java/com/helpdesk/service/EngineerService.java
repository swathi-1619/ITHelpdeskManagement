
package com.helpdesk.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.helpdesk.dto.ResolveTicketDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.dto.UpdateTicketStatusDTO;
import com.helpdesk.entity.TicketStatus;
import com.helpdesk.entity.Tickets;
import com.helpdesk.repository.TicketRepository;

@Service
public class EngineerService {

    private final TicketRepository ticketRepo;

    public EngineerService(TicketRepository ticketRepo) {
        this.ticketRepo = ticketRepo;
    }

    // View tickets assigned to the logged-in engineer
    public List<TicketResponseDTO> getAssignedTickets(int engineerId) {

        List<Tickets> tickets =
                ticketRepo.findByAssignedEngineer_UserId(engineerId);

        List<TicketResponseDTO> ticketList = new ArrayList<>();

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
    
    

public TicketResponseDTO getTicketDetails(int ticketId, int engineerId) {

    // Step 1: Find ticket using ticket ID
    Tickets ticket = ticketRepo.findById(ticketId)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Ticket not found"));

    // Step 2: Check whether this ticket belongs to the logged-in engineer
    if (ticket.getAssignedEngineer() == null ||
            ticket.getAssignedEngineer().getUserId() != engineerId) {

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Ticket not found");
    }

    // Step 3: Get employee name
    String employeeName = null;

    if (ticket.getEmployee() != null) {
        employeeName = ticket.getEmployee().getFullName();
    }

    // Step 4: Get engineer name
    String engineerName = null;

    if (ticket.getAssignedEngineer() != null) {
        engineerName = ticket.getAssignedEngineer().getFullName();
    }

    // Step 5: Convert entity into DTO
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

	public String updateTicketStatus(
        int ticketId,
        int engineerId,
        UpdateTicketStatusDTO dto) {

    // Find the ticket
    Tickets ticket = ticketRepo.findById(ticketId)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Ticket not found"));

    // Check whether this ticket belongs to this engineer
    if (ticket.getAssignedEngineer() == null ||
            ticket.getAssignedEngineer().getUserId() != engineerId) {

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Ticket not found");
    }

    // Get current status
    TicketStatus currentStatus = ticket.getStatus();

    // Get new status from request
    TicketStatus newStatus;

    try {
        newStatus = TicketStatus.valueOf(dto.getStatus().toUpperCase());
    } catch (Exception e) {
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid ticket status");
    }

    // Validate status transition
    if (currentStatus == TicketStatus.ASSIGNED &&
            newStatus == TicketStatus.IN_PROGRESS) {

        ticket.setStatus(newStatus);

    } else if (currentStatus == TicketStatus.IN_PROGRESS &&
            newStatus == TicketStatus.RESOLVED) {

        ticket.setStatus(newStatus);

    } else if (currentStatus == TicketStatus.REOPENED &&
            newStatus == TicketStatus.IN_PROGRESS) {

        ticket.setStatus(newStatus);

    } else {
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid status update from " + currentStatus + " to " + newStatus);
    }

    // Save updated ticket
    ticketRepo.save(ticket);

    return "Ticket status updated successfully";
}
		
	public String resolveTicket(
	        int ticketId,
	        int engineerId,
	        ResolveTicketDTO dto) {

	    Tickets ticket = ticketRepo.findById(ticketId)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Ticket not found"));

	    // Check whether this ticket belongs to this engineer
	    if (ticket.getAssignedEngineer() == null ||
	            ticket.getAssignedEngineer().getUserId() != engineerId) {

	        throw new ResponseStatusException(
	                HttpStatus.NOT_FOUND, "Ticket not found");
	    }

	    // Check current status
	    if (ticket.getStatus() != TicketStatus.IN_PROGRESS) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Only IN_PROGRESS tickets can be resolved");
	    }

	    // Validate resolution
	    if (dto.getResolution() == null ||
	            dto.getResolution().trim().isEmpty()) {

	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Resolution cannot be empty");
	    }

	    // Save resolution
	    ticket.setResolution(dto.getResolution());

	    // Change status
	    ticket.setStatus(TicketStatus.RESOLVED);

	    // Save ticket
	    ticketRepo.save(ticket);

	    return "Ticket resolved successfully";
	}

}
