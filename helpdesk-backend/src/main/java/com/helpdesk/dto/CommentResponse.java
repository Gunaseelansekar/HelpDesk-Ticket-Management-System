
package com.helpdesk.dto;

import java.time.LocalDateTime;

public class CommentResponse {

    private Long id;
    private String message;
    private String userName;
    private String userEmail;
    private LocalDateTime createdAt;

    public CommentResponse() {
    }

    public CommentResponse(
            Long id,
            String message,
            String userName,
            String userEmail,
            LocalDateTime createdAt) {

        this.id = id;
        this.message = message;
        this.userName = userName;
        this.userEmail = userEmail;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
