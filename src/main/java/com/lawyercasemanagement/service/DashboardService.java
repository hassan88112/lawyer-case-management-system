package com.lawyercasemanagement.service;

import com.lawyercasemanagement.model.CaseStatus;
import com.lawyercasemanagement.model.LegalCase;
import com.lawyercasemanagement.repository.CaseSessionRepository;
import com.lawyercasemanagement.repository.LegalCaseRepository;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final LegalCaseRepository legalCaseRepository;
    private final CaseSessionRepository caseSessionRepository;

    public DashboardService(LegalCaseRepository legalCaseRepository, CaseSessionRepository caseSessionRepository) {
        this.legalCaseRepository = legalCaseRepository;
        this.caseSessionRepository = caseSessionRepository;
    }

    public List<DashboardRow> getDashboardRows() {
        LocalDate today = LocalDate.now();

        return legalCaseRepository.findAll().stream()
                .sorted(Comparator.comparing(LegalCase::getExpectedEndDate))
                .map(legalCase -> new DashboardRow(
                        legalCase.getId(),
                        legalCase.getCaseName(),
                        legalCase.getStatus().name().replace('_', ' '),
                        legalCase.getLawyer().getName(),
                        legalCase.getSessions().stream()
                                .map(session -> session.getSessionDate())
                                .filter(date -> !date.isBefore(today))
                                .min(LocalDate::compareTo)
                                .orElse(null),
                        legalCase.getJudgeName(),
                        legalCase.getClients().size()
                ))
                .toList();
    }

    public long getTotalCases() {
        return legalCaseRepository.count();
    }

    public long getActiveCases() {
        return legalCaseRepository.findAllByStatusNot(CaseStatus.CLOSED).size();
    }

    public long getUpcomingSessionsCount() {
        LocalDate today = LocalDate.now();
        return caseSessionRepository.findBySessionDateBetween(today, today.plusDays(7)).size();
    }
}
