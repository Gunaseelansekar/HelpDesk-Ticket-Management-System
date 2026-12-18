
package com.helpdesk.service;

import com.helpdesk.dto.DashboardResponse;
import com.helpdesk.repository.TicketRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final TicketRepository ticketRepository;

    public DashboardService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public DashboardResponse getDashboardStats() {

        long total = ticketRepository.count();

        long open = ticketRepository.countByStatus("OPEN");

        long inProgress = ticketRepository.countByStatus("IN_PROGRESS");

        long resolved = ticketRepository.countByStatus("RESOLVED");

        return new DashboardResponse(
                total,
                open,
                inProgress,
                resolved
        );
    }
}
