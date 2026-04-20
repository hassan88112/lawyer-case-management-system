package com.lawyercasemanagement.config;

import com.lawyercasemanagement.model.CaseSession;
import com.lawyercasemanagement.model.CaseStatus;
import com.lawyercasemanagement.model.Client;
import com.lawyercasemanagement.model.Lawyer;
import com.lawyercasemanagement.model.LegalCase;
import com.lawyercasemanagement.repository.ClientRepository;
import com.lawyercasemanagement.repository.LawyerRepository;
import com.lawyercasemanagement.repository.LegalCaseRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner seedData(
            LawyerRepository lawyerRepository,
            ClientRepository clientRepository,
            LegalCaseRepository legalCaseRepository
    ) {
        return args -> {
            if (legalCaseRepository.count() > 0) {
                return;
            }

            Lawyer sara = new Lawyer("Sara Adel", "Corporate Law", "01000000001", "sara.adel@lawfirm.test");
            Lawyer omar = new Lawyer("Omar Hassan", "Litigation", "01000000002", "omar.hassan@lawfirm.test");

            sara = lawyerRepository.save(sara);
            omar = lawyerRepository.save(omar);

            Client maha = clientRepository.save(new Client("Maha Ali", "29801011234567", "maha.ali@example.com", "01111111111"));
            Client karim = clientRepository.save(new Client("Karim Nabil", "29902021234567", "karim.nabil@example.com", "01222222222"));
            Client noha = clientRepository.save(new Client("Noha Samir", "30003031234567", "noha.samir@example.com", "01555555555"));

            LegalCase mergerCase = new LegalCase(
                    "Nile Holdings Merger Review",
                    "Advisory case for merger review, compliance follow-up, and regulator correspondence.",
                    LocalDate.now().minusWeeks(2),
                    LocalDate.now().plusMonths(2),
                    CaseStatus.IN_PROGRESS,
                    "Judge Ibrahim Tarek",
                    sara
            );
            mergerCase.addClient(maha);
            mergerCase.addClient(karim);
            mergerCase.addSession(new CaseSession(LocalDate.now().plusDays(2), "Prepare final compliance memo before review hearing."));
            mergerCase.addSession(new CaseSession(LocalDate.now().plusDays(14), "Attend regulator hearing and submit supporting exhibits."));

            LegalCase laborCase = new LegalCase(
                    "Workplace Dispute Settlement",
                    "Employment dispute involving settlement negotiations, witness preparation, and document review.",
                    LocalDate.now().minusMonths(1),
                    LocalDate.now().plusWeeks(3),
                    CaseStatus.PENDING_REVIEW,
                    "Judge Salma Fouad",
                    omar
            );
            laborCase.addClient(noha);
            laborCase.addSession(new CaseSession(LocalDate.now().plusDays(5), "Settlement conference with both parties present."));

            LegalCase closedCase = new LegalCase(
                    "Property Registration Appeal",
                    "Appeal regarding registration delay and administrative review. Resolved successfully.",
                    LocalDate.now().minusMonths(6),
                    LocalDate.now().minusDays(10),
                    CaseStatus.CLOSED,
                    "Judge Hany Kamel",
                    omar
            );
            closedCase.addClient(karim);
            closedCase.addSession(new CaseSession(LocalDate.now().minusDays(20), "Final judgment issued in favor of the client."));

            legalCaseRepository.save(mergerCase);
            legalCaseRepository.save(laborCase);
            legalCaseRepository.save(closedCase);
        };
    }
}
