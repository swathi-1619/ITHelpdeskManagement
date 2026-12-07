package com.helpdesk.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.helpdesk.dto.CreateTicketDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/tickets")
    public String createTicket(
            @RequestAttribute("userId") int employeeId,
            @RequestBody CreateTicketDTO dto) {

        return employeeService.createTicket(employeeId, dto);
    }
    
    @GetMapping("/tickets")
    public List<TicketResponseDTO> getMyTickets(
            @RequestAttribute("userId") int employeeId) {

        return employeeService.getMyTickets(employeeId);
    }
    
    @GetMapping("/tickets/{ticketId}")
    public TicketResponseDTO getTicketStatus(
            @PathVariable int ticketId,
            @RequestAttribute("userId") int employeeId) {

        return employeeService.getTicketStatus(ticketId, employeeId);
    }
    
    @PutMapping("/tickets/{ticketId}/notify-admin")
    public String notifyAdmin(
            @PathVariable int ticketId,
            @RequestAttribute("userId") int employeeId) {

        return employeeService.notifyAdmin(ticketId, employeeId);
    }
}