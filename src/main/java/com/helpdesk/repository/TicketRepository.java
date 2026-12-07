package com.helpdesk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.helpdesk.entity.TicketStatus;
import com.helpdesk.entity.Tickets;

public interface TicketRepository extends JpaRepository<Tickets, Integer>{
	List<Tickets> findByAssignedEngineer_UserId(int userId);
	
	List<Tickets> findByEmployee_UserId(int userId);
	
	List<Tickets> findByAdminNotifiedTrueAndStatus(TicketStatus status);
}
