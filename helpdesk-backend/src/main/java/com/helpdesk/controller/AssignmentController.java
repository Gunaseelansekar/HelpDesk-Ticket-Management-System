package com.helpdesk.controller;

import com.helpdesk.dto.AssignTicketRequest;
import com.helpdesk.service.AssignmentService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String assignTicket(
            @RequestBody AssignTicketRequest request) {

        return assignmentService.assignTicket(request);
    }
}