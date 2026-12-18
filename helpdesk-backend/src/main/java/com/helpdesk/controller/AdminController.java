
package com.helpdesk.controller;

import com.helpdesk.dto.TicketResponse;
import com.helpdesk.dto.UserResponse;
import com.helpdesk.dto.UpdateRoleRequest;
import com.helpdesk.dto.UpdatePriorityRequest;
import com.helpdesk.service.TicketService;
import com.helpdesk.service.UserService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final TicketService ticketService;
    private final UserService userService;

    public AdminController(
            TicketService ticketService,
            UserService userService) {

        this.ticketService = ticketService;
        this.userService = userService;
    }

    // View all tickets
    @GetMapping("/tickets")
    public List<TicketResponse> getAllTickets() {
        return ticketService.getAllTickets();
    }

    // View all users
    @GetMapping("/users")
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    // Update user role
    @PutMapping("/users/{userId}/role")
    public UserResponse updateUserRole(
            @PathVariable Long userId,
            @RequestBody UpdateRoleRequest request) {

        return userService.updateUserRole(userId, request);
    }

    // Update ticket priority
    @PutMapping("/tickets/{ticketId}/priority")
    public TicketResponse updateTicketPriority(
            @PathVariable Long ticketId,
            @RequestBody UpdatePriorityRequest request) {

        return ticketService.updateTicketPriority(ticketId, request);
    }

    // Delete ticket
    @DeleteMapping("/tickets/{ticketId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTicket(@PathVariable Long ticketId) {
        ticketService.deleteTicket(ticketId);
    }
}
