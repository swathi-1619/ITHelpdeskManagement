
package com.helpdesk.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.helpdesk.dto.AssignTicketDTO;
import com.helpdesk.dto.EmployeeDTO;
import com.helpdesk.dto.TicketResponseDTO;
import com.helpdesk.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/employees")
    public List<EmployeeDTO> getAllEmployees() {
        return adminService.getAllEmployees();
    }
    

    @GetMapping("/engineers")
    public List<EmployeeDTO> getAllEngineers() {
    	return adminService.getAllEngineers();
    }
    
    @GetMapping("/tickets")
    public List<TicketResponseDTO> getAllTickets() {

        return adminService.getAllTickets();

    }
    
    @PostMapping("/assign-ticket")
    public String assignTicket(@RequestBody AssignTicketDTO dto) {

        return adminService.assignTicket(dto);
    }
    
    @GetMapping("/notifications")
    public List<TicketResponseDTO> getNotifiedTickets() {
        return adminService.getNotifiedTickets();
    }
    
    @PutMapping("/tickets/{ticketId}/close")
    public String closeTicket(@PathVariable int ticketId) {
        return adminService.closeTicket(ticketId);
    }

}
