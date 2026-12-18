package com.helpdesk.dto;

import java.time.LocalDateTime;

public class AssignmentResponse {

    private Long assignmentId;
    private Long ticketId;
    private String title;
    private String description;
    private String status;
    private String priority;
    private String createdBy;
    private LocalDateTime assignedDate;

    public AssignmentResponse() {
    }

    public AssignmentResponse(
            Long assignmentId,
            Long ticketId,
            String title,
            String description,
            String status,
            String priority,
            String createdBy,
            LocalDateTime assignedDate) {

        this.assignmentId = assignmentId;
        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.createdBy = createdBy;
        this.assignedDate = assignedDate;
    }

    public Long getAssignmentId() {
        return assignmentId;
    }

    public Long getTicketId() {
        return ticketId;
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

    public LocalDateTime getAssignedDate() {
        return assignedDate;
    }
}