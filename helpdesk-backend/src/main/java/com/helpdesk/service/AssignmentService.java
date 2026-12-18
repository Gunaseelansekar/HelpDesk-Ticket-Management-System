package com.helpdesk.service;

import com.helpdesk.dto.AssignTicketRequest;
import com.helpdesk.entity.Assignment;
import com.helpdesk.entity.Ticket;
import com.helpdesk.entity.User;
import com.helpdesk.repository.AssignmentRepository;
import com.helpdesk.repository.TicketRepository;
import com.helpdesk.repository.UserRepository;
import com.helpdesk.dto.AssignmentResponse;
import com.helpdesk.entity.Assignment;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.helpdesk.dto.UpdateTicketStatusRequest;
import com.helpdesk.entity.Ticket;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;


@Service
public class AssignmentService {

    public String updateTicketStatus(
            Long ticketId,
            UpdateTicketStatusRequest request) {

        // Get logged-in user's email
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        // Check whether this ticket is assigned to this employee
        boolean assigned = assignmentRepository
                .existsByTicket_IdAndEmployee_Email(ticketId, email);

        if (!assigned) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not assigned to this ticket"
            );
        }

        // Validate status
        String status = request.getStatus().toUpperCase();

        if (!status.equals("IN_PROGRESS")
                && !status.equals("RESOLVED")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid ticket status"
            );
        }

        // Find ticket
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ticket not found"
                ));

        // Update and save
        ticket.setStatus(status);
        ticketRepository.save(ticket);

        return "Ticket status updated successfully!";
    }

    public List<AssignmentResponse> getMyAssignments() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        List<Assignment> assignments =
                assignmentRepository.findByEmployee_Email(email);

        return assignments.stream()
                .map(assignment -> new AssignmentResponse(
                        assignment.getId(),
                        assignment.getTicket().getId(),
                        assignment.getTicket().getTitle(),
                        assignment.getTicket().getDescription(),
                        assignment.getTicket().getStatus(),
                        assignment.getTicket().getPriority(),
                        assignment.getTicket().getCreatedBy().getEmail(),
                        assignment.getAssignedDate()
                ))
                .toList();
    }


    private final AssignmentRepository assignmentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public AssignmentService(
            AssignmentRepository assignmentRepository,
            TicketRepository ticketRepository,
            UserRepository userRepository) {

        this.assignmentRepository = assignmentRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    public String assignTicket(AssignTicketRequest request) {

        String adminEmail = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Admin not found"));

        if (!"ADMIN".equals(admin.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Only admins can assign tickets");
        }

        Ticket ticket = ticketRepository.findById(request.getTicketId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found"));

        User employee = userRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found"));

        if (!"SUPPORT".equals(employee.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Selected user is not a support employee");
        }

        Assignment assignment = new Assignment();

        assignment.setTicket(ticket);
        assignment.setEmployee(employee);
        assignment.setAssignedBy(admin);
        assignment.setAssignedDate(LocalDateTime.now());

        assignmentRepository.save(assignment);

        return "Ticket assigned successfully!";
    }
}