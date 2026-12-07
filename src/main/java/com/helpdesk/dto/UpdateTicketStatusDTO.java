package com.helpdesk.dto;

public class UpdateTicketStatusDTO {

    private String status;

    public UpdateTicketStatusDTO() {
        super();
    }

    public UpdateTicketStatusDTO(String status) {
        super();
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}