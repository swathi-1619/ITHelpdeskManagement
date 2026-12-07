
package com.helpdesk.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.helpdesk.dto.ResolveTicketDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.dto.UpdateTicketStatusDTO;
import com.helpdesk.service.EngineerService;

@RestController
@RequestMapping("/api/engineer")
public class EngineerController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    // View tickets assigned to the logged-in engineer
    @GetMapping("/tickets")
    public List<TicketResponseDTO> getAssignedTickets(
            @RequestAttribute("userId") int engineerId) {

        return engineerService.getAssignedTickets(engineerId);
    }
    

    @GetMapping("/tickets/{ticketId}")
    public TicketResponseDTO getTicketDetails(
        @PathVariable int ticketId,
        @RequestAttribute("userId") int engineerId) {

    	return engineerService.getTicketDetails(ticketId, engineerId);
    }
    
    
    @PutMapping("/tickets/{ticketId}/status")
    public String updateTicketStatus(
            @PathVariable int ticketId,
            @RequestAttribute("userId") int engineerId,
            @RequestBody UpdateTicketStatusDTO dto) {

        return engineerService.updateTicketStatus(
                ticketId, engineerId, dto);
    }
    
    @PutMapping("/tickets/{ticketId}/resolve")
    public String resolveTicket(
            @PathVariable int ticketId,
            @RequestAttribute("userId") int engineerId,
            @RequestBody ResolveTicketDTO dto) {

        return engineerService.resolveTicket(
                ticketId, engineerId, dto);
    }
}
