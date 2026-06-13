package com.taha.degree.controller;

import com.taha.degree.service.ProgressService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProgressController {
    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @GetMapping("/progress")
    public String progress(Model model) {
        model.addAttribute("programName", "Computer Science Major Concentration (B.A.)");
        model.addAttribute("report", progressService.getProgressReport());
        model.addAttribute("groupProgress", progressService.getGroupProgress());
        model.addAttribute("remainingRequiredCourses", progressService.getRemainingRequiredCourses());
        return "progress";
    }
}
