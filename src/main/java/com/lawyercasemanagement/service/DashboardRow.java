package com.lawyercasemanagement.service;

import java.time.LocalDate;

public record DashboardRow(
        Long caseId,
        String caseName,
        String status,
        String lawyerName,
        LocalDate nextSessionDate,
        String judgeName,
        int clientCount
) {
}
