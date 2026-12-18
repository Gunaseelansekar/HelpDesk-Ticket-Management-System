package com.helpdesk.repository;

import com.helpdesk.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    boolean existsByIdAndCreatedBy_Email(
            Long ticketId,
            String email
    );
    long countByStatus(String status);

    List<Ticket> findByCreatedBy_Email(String email);

}