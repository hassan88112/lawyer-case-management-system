package com.lawyercasemanagement.service;

import com.lawyercasemanagement.config.NotificationProperties;
import com.lawyercasemanagement.model.CaseSession;
import com.lawyercasemanagement.repository.CaseSessionRepository;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    private final CaseSessionRepository caseSessionRepository;
    private final JavaMailSender mailSender;
    private final NotificationProperties notificationProperties;

    public NotificationService(
            CaseSessionRepository caseSessionRepository,
            JavaMailSender mailSender,
            NotificationProperties notificationProperties
    ) {
        this.caseSessionRepository = caseSessionRepository;
        this.mailSender = mailSender;
        this.notificationProperties = notificationProperties;
    }

    @Scheduled(cron = "0 0 8 * * *")
    public void notifyUpcomingSessions() {
        if (!notificationProperties.isEnabled()) {
            return;
        }

        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(notificationProperties.getDaysAhead());
        List<CaseSession> sessions = caseSessionRepository.findBySessionDateBetween(startDate, endDate);

        for (CaseSession session : sessions) {
            String recipient = session.getLegalCase().getLawyer().getEmail();
            if (recipient == null || recipient.isBlank()) {
                continue;
            }

            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(recipient);
                message.setSubject("Upcoming court session reminder");
                message.setText(
                        "Case: " + session.getLegalCase().getCaseName() + System.lineSeparator()
                                + "Session date: " + session.getSessionDate() + System.lineSeparator()
                                + "Notes: " + session.getSessionNotes()
                );
                mailSender.send(message);
            } catch (Exception exception) {
                logger.warn("Unable to send session notification for case {}", session.getLegalCase().getCaseName(), exception);
            }
        }
    }
}
