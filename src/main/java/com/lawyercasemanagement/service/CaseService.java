package com.lawyercasemanagement.service;

import com.lawyercasemanagement.exception.ResourceNotFoundException;
import com.lawyercasemanagement.model.CaseForm;
import com.lawyercasemanagement.model.Client;
import com.lawyercasemanagement.model.Lawyer;
import com.lawyercasemanagement.model.LegalCase;
import com.lawyercasemanagement.repository.ClientRepository;
import com.lawyercasemanagement.repository.LawyerRepository;
import com.lawyercasemanagement.repository.LegalCaseRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CaseService {

    private final LegalCaseRepository legalCaseRepository;
    private final LawyerRepository lawyerRepository;
    private final ClientRepository clientRepository;

    public CaseService(
            LegalCaseRepository legalCaseRepository,
            LawyerRepository lawyerRepository,
            ClientRepository clientRepository
    ) {
        this.legalCaseRepository = legalCaseRepository;
        this.lawyerRepository = lawyerRepository;
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    public List<LegalCase> findAllCases() {
        return legalCaseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public LegalCase getCaseById(Long id) {
        return legalCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Case with id " + id + " was not found."));
    }

    @Transactional
    public LegalCase createCase(CaseForm caseForm) {
        Lawyer lawyer = lawyerRepository.findById(caseForm.getLawyerId())
                .orElseThrow(() -> new ResourceNotFoundException("Selected lawyer was not found."));

        LegalCase legalCase = new LegalCase(
                caseForm.getCaseName(),
                caseForm.getCaseDetails(),
                caseForm.getStartDate(),
                caseForm.getExpectedEndDate(),
                caseForm.getStatus(),
                caseForm.getJudgeName(),
                lawyer
        );

        for (Long clientId : caseForm.getClientIds()) {
            Client client = clientRepository.findById(clientId)
                    .orElseThrow(() -> new ResourceNotFoundException("Selected client was not found."));
            legalCase.addClient(client);
        }

        return legalCaseRepository.save(legalCase);
    }
}
