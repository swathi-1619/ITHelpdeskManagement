package com.helpdesk.dto;

public class AssignTicketDTO {

    private int ticketId;
    private int engineerId;

    public AssignTicketDTO() {
        super();
    }

    public AssignTicketDTO(int ticketId, int engineerId) {
        super();
        this.ticketId = ticketId;
        this.engineerId = engineerId;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getEngineerId() {
        return engineerId;
    }

    public void setEngineerId(int engineerId) {
        this.engineerId = engineerId;
    }
}