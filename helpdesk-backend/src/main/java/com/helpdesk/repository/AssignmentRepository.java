package com.helpdesk.repository;

import com.helpdesk.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository
        extends JpaRepository<Assignment, Long> {

    boolean existsByTicket_IdAndEmployee_Email(
            Long ticketId,
            String email
    );


    void deleteByTicket_Id(Long ticketId);

    List<Assignment> findByEmployee_Email(String email);
}