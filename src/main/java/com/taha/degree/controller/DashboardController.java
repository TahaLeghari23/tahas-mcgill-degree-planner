package com.taha.degree.controller;

import com.taha.degree.service.DashboardService;
import com.taha.degree.service.PrerequisiteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final DashboardService dashboardService;
    private final PrerequisiteService prerequisiteService;

    public DashboardController(DashboardService dashboardService, PrerequisiteService prerequisiteService) {
        this.dashboardService = dashboardService;
        this.prerequisiteService = prerequisiteService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        DashboardService.DashboardStats stats = dashboardService.getDashboardStats();

        model.addAttribute("studentName", "Taha");
        model.addAttribute("programName", "Computer Science Major Concentration (B.A.)");
        model.addAttribute("targetCredits", stats.targetCredits());
        model.addAttribute("completedCredits", stats.completedCredits());
        model.addAttribute("selectedCredits", stats.selectedCredits());
        model.addAttribute("requiredCredits", stats.requiredSelectedCredits() + "/18");
        model.addAttribute("complementaryCredits", stats.complementarySelectedCredits() + "/18");
        model.addAttribute("progressPercent", stats.progressPercent());
        model.addAttribute("prerequisiteWarningCount", prerequisiteService.countPlannerWarnings());
        model.addAttribute("missingRequiredCourses", dashboardService.getMissingRequiredCourses());
        model.addAttribute("nextPlannedCourses", dashboardService.getNextPlannedCourses());
        return "dashboard";
    }
}
