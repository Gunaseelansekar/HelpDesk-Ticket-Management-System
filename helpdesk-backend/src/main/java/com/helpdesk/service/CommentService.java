
package com.helpdesk.service;

import com.helpdesk.dto.CommentRequest;
import com.helpdesk.dto.CommentResponse;
import com.helpdesk.entity.Comment;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.User;
import com.helpdesk.repository.AssignmentRepository;
import com.helpdesk.repository.CommentRepository;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final AssignmentRepository assignmentRepository;

    public CommentService(
            CommentRepository commentRepository,
            TicketRepository ticketRepository,
            UserRepository userRepository,
            AssignmentRepository assignmentRepository) {

        this.commentRepository = commentRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.assignmentRepository = assignmentRepository;
    }

    // Check ticket access
    private void checkTicketAccess(Long ticketId, User user) {

        String role = user.getRole();
        String email = user.getEmail();

        // Admin can access every ticket
        if ("ADMIN".equals(role)) {
            return;
        }

        // Employee can access their own tickets
        if ("EMPLOYEE".equals(role)
                && ticketRepository.existsByIdAndCreatedBy_Email(
                ticketId, email)) {
            return;
        }

        // Support can access assigned tickets
        if ("SUPPORT".equals(role)
                && assignmentRepository.existsByTicket_IdAndEmployee_Email(
                ticketId, email)) {
            return;
        }

        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You are not authorized to access this ticket"
        );
    }

    // Add comment
    public CommentResponse addComment(
            Long ticketId,
            CommentRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ticket not found"
                ));

        checkTicketAccess(ticketId, user);

        Comment comment = new Comment();
        comment.setTicket(ticket);
        comment.setUser(user);
        comment.setMessage(request.getMessage());
        comment.setCreatedAt(LocalDateTime.now());

        Comment savedComment = commentRepository.save(comment);

        return new CommentResponse(
                savedComment.getId(),
                savedComment.getMessage(),
                user.getName(),
                user.getEmail(),
                savedComment.getCreatedAt()
        );
    }

    // Get comments
    public List<CommentResponse> getComments(Long ticketId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ticket not found"
                ));

        checkTicketAccess(ticketId, user);

        List<Comment> comments =
                commentRepository.findByTicket_IdOrderByCreatedAtAsc(ticketId);

        return comments.stream()
                .map(comment -> new CommentResponse(
                        comment.getId(),
                        comment.getMessage(),
                        comment.getUser().getName(),
                        comment.getUser().getEmail(),
                        comment.getCreatedAt()
                ))
                .toList();
    }
}
