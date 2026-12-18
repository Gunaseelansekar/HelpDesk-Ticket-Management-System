package com.helpdesk.dto;

public class TicketResponse {

    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String createdBy;

    public TicketResponse() {
    }

    public TicketResponse(
            Long id,
            String title,
            String description,
            String status,
            String priority,
            String createdBy) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public String getCreatedBy() {
        return createdBy;
    }
}