
package com.helpdesk.controller;

import com.helpdesk.dto.AssignmentResponse;
import com.helpdesk.service.AssignmentService;

import org.springframework.web.bind.annotation.*;
import com.helpdesk.dto.UpdateTicketStatusRequest;
import java.util.List;

@RestController
@RequestMapping("/api/support")
public class SupportController {

    private final AssignmentService assignmentService;

    public SupportController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PutMapping("/tickets/{ticketId}/status")
    public String updateTicketStatus(
            @PathVariable Long ticketId,
            @RequestBody UpdateTicketStatusRequest request) {

        return assignmentService.updateTicketStatus(ticketId, request);
    }
    @GetMapping("/assignments")
    public List<AssignmentResponse> getMyAssignments() {
        return assignmentService.getMyAssignments();



    }
}
