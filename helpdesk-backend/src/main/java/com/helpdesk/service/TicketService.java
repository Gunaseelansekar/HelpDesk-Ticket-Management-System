
package com.helpdesk.service;

import com.helpdesk.dto.CreateTicketRequest;
import com.helpdesk.dto.TicketResponse;
import com.helpdesk.dto.UpdatePriorityRequest;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.User;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UserRepository;
import com.helpdesk.repository.CommentRepository;
import com.helpdesk.repository.AssignmentRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final AssignmentRepository assignmentRepository;

    public TicketService(
            TicketRepository ticketRepository,
            UserRepository userRepository,
            CommentRepository commentRepository,
            AssignmentRepository assignmentRepository) {

        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
        this.assignmentRepository = assignmentRepository;
    }

    // Create a new ticket
    public TicketResponse createTicket(CreateTicketRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Ticket ticket = new Ticket();

        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setPriority(request.getPriority());
        ticket.setStatus("OPEN");
        ticket.setCreatedBy(user);

        Ticket savedTicket = ticketRepository.save(ticket);

        return new TicketResponse(
                savedTicket.getId(),
                savedTicket.getTitle(),
                savedTicket.getDescription(),
                savedTicket.getStatus(),
                savedTicket.getPriority(),
                savedTicket.getCreatedBy().getEmail()
        );
    }

    // View my tickets
    public List<TicketResponse> getMyTickets() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        List<Ticket> tickets =
                ticketRepository.findByCreatedBy_Email(email);

        return tickets.stream()
                .map(ticket -> new TicketResponse(
                        ticket.getId(),
                        ticket.getTitle(),
                        ticket.getDescription(),
                        ticket.getStatus(),
                        ticket.getPriority(),
                        ticket.getCreatedBy().getEmail()
                ))
                .toList();
    }

    // View all tickets
    public List<TicketResponse> getAllTickets() {

        List<Ticket> tickets = ticketRepository.findAll();

        return tickets.stream()
                .map(ticket -> new TicketResponse(
                        ticket.getId(),
                        ticket.getTitle(),
                        ticket.getDescription(),
                        ticket.getStatus(),
                        ticket.getPriority(),
                        ticket.getCreatedBy().getEmail()
                ))
                .toList();
    }

    // Update ticket priority
    public TicketResponse updateTicketPriority(
            Long ticketId,
            UpdatePriorityRequest request) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"
                ));

        if (request.getPriority() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Priority is required"
            );
        }

        String newPriority = request.getPriority().trim().toUpperCase();

        if (!newPriority.equals("LOW")
                && !newPriority.equals("MEDIUM")
                && !newPriority.equals("HIGH")
                && !newPriority.equals("URGENT")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid priority"
            );
        }

        ticket.setPriority(newPriority);

        Ticket updatedTicket = ticketRepository.save(ticket);

        return new TicketResponse(
                updatedTicket.getId(),
                updatedTicket.getTitle(),
                updatedTicket.getDescription(),
                updatedTicket.getStatus(),
                updatedTicket.getPriority(),
                updatedTicket.getCreatedBy().getEmail()
        );
    }

    // Delete ticket and related records
    @Transactional
    public void deleteTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"
                ));

        commentRepository.deleteByTicket_Id(ticketId);

        assignmentRepository.deleteByTicket_Id(ticketId);

        ticketRepository.delete(ticket);
    }
}
