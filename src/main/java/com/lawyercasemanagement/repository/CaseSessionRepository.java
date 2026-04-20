package com.lawyercasemanagement.repository;

import com.lawyercasemanagement.model.CaseSession;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaseSessionRepository extends JpaRepository<CaseSession, Long> {

    @EntityGraph(attributePaths = {"legalCase", "legalCase.lawyer"})
    List<CaseSession> findBySessionDateBetween(LocalDate startDate, LocalDate endDate);
}
