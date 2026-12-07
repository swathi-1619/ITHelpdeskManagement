
package com.helpdesk.dto;

import java.time.LocalDateTime;

import com.helpdesk.entity.TicketCategory;
import com.helpdesk.entity.TicketPriority;
import com.helpdesk.entity.TicketStatus;

public class TicketResponseDTO {

    private int ticketId;
    private String employeeName;
    private String title;
    private String description;
    private TicketCategory category;
    private TicketPriority priority;
    private TicketStatus status;
    private String engineerName;
    private String resolution;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TicketResponseDTO() {
        super();
    }

    public TicketResponseDTO(int ticketId, String employeeName,
            String title, String description,
            TicketCategory category, TicketPriority priority,
            TicketStatus status, String engineerName,
            String resolution, LocalDateTime createdAt,
            LocalDateTime updatedAt) {

        this.ticketId = ticketId;
        this.employeeName = employeeName;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.engineerName = engineerName;
        this.resolution = resolution;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    
    // Generate getters and setters for all fields
	public int getTicketId() {
		return ticketId;
	}

	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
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

	public String getEngineerName() {
		return engineerName;
	}

	public void setEngineerName(String engineerName) {
		this.engineerName = engineerName;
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

  
    
}

