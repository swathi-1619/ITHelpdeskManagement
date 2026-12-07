package com.helpdesk.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "tickets")
public class Tickets {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id")
    private int ticketId;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Users employee;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private TicketCategory category;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private TicketPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TicketStatus status;

    @ManyToOne
    @JoinColumn(name = "assigned_engineer_id")
    private Users assignedEngineer;

    @Column(name = "resolution")
    private String resolution;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    @Column(name = "employee_confirmed_at")
    private LocalDateTime employeeConfirmedAt;
    
    @Column(name = "admin_notified")
    private boolean adminNotified;

	public Tickets() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Tickets(int ticketId, Users employee, String title, String description, TicketCategory category,
			TicketPriority priority, TicketStatus status, Users assignedEngineer, String resolution,
			LocalDateTime createdAt, LocalDateTime updatedAt, LocalDateTime employeeConfirmedAt) {
		super();
		this.ticketId = ticketId;
		this.employee = employee;
		this.title = title;
		this.description = description;
		this.category = category;
		this.priority = priority;
		this.status = status;
		this.assignedEngineer = assignedEngineer;
		this.resolution = resolution;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.employeeConfirmedAt = employeeConfirmedAt;
	}
	
	// Generate getters and setters for all fields

	public int getTicketId() {
		return ticketId;
	}

	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	public Users getEmployee() {
		return employee;
	}

	public void setEmployee(Users employee) {
		this.employee = employee;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public TicketCategory getCategory() {
		return category;
	}

	public void setCategory(TicketCategory category) {
		this.category = category;
	}

	public TicketPriority getPriority() {
		return priority;
	}

	public void setPriority(TicketPriority priority) {
		this.priority = priority;
	}

	public TicketStatus getStatus() {
		return status;
	}

	public void setStatus(TicketStatus status) {
		this.status = status;
	}

	public Users getAssignedEngineer() {
		return assignedEngineer;
	}

	public void setAssignedEngineer(Users assignedEngineer) {
		this.assignedEngineer = assignedEngineer;
	}

	public String getResolution() {
		return resolution;
	}

	public void setResolution(String resolution) {
		this.resolution = resolution;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public LocalDateTime getEmployeeConfirmedAt() {
		return employeeConfirmedAt;
	}

	public void setEmployeeConfirmedAt(LocalDateTime employeeConfirmedAt) {
		this.employeeConfirmedAt = employeeConfirmedAt;
	}
	
	public boolean isAdminNotified() {
	    return adminNotified;
	}

	public void setAdminNotified(boolean adminNotified) {
	    this.adminNotified = adminNotified;
	}

    
    
}