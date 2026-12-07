package com.helpdesk.dto;

public class ResolveTicketDTO {

    private String resolution;

    public ResolveTicketDTO() {
        super();
    }

    public ResolveTicketDTO(String resolution) {
        super();
        this.resolution = resolution;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }
}