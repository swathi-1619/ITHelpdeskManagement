package com.helpdesk.dto;

import com.helpdesk.entity.TicketCategory;
import com.helpdesk.entity.TicketPriority;

public class CreateTicketDTO {

    private String title;
    private String description;
    private TicketCategory category;
    private TicketPriority priority;

    public CreateTicketDTO() {
        super();
    }

    public CreateTicketDTO(String title, String description,
            TicketCategory category, TicketPriority priority) {
        super();
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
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
}