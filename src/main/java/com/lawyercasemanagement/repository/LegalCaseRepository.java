package com.lawyercasemanagement.repository;

import com.lawyercasemanagement.model.CaseStatus;
import com.lawyercasemanagement.model.LegalCase;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LegalCaseRepository extends JpaRepository<LegalCase, Long> {

    @Override
    @EntityGraph(attributePaths = {"lawyer", "clients", "sessions"})
    List<LegalCase> findAll();

    @Override
    @EntityGraph(attributePaths = {"lawyer", "clients", "sessions"})
    Optional<LegalCase> findById(Long id);

    @EntityGraph(attributePaths = {"lawyer", "clients", "sessions"})
    List<LegalCase> findAllByStatusNot(CaseStatus status);
}
