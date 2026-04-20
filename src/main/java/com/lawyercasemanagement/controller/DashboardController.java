package com.lawyercasemanagement.controller;

import com.lawyercasemanagement.service.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("dashboardRows", dashboardService.getDashboardRows());
        model.addAttribute("totalCases", dashboardService.getTotalCases());
        model.addAttribute("activeCases", dashboardService.getActiveCases());
        model.addAttribute("upcomingSessions", dashboardService.getUpcomingSessionsCount());
        return "dashboard";
    }
}
