package com.taha.degree.controller;

import com.taha.degree.model.PlanStatus;
import com.taha.degree.model.PlannedCourse;
import com.taha.degree.repository.PlannedCourseRepository;
import com.taha.degree.service.PrerequisiteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PlannerController {
    private final PlannedCourseRepository plannedCourseRepository;
    private final PrerequisiteService prerequisiteService;

    public PlannerController(PlannedCourseRepository plannedCourseRepository, PrerequisiteService prerequisiteService) {
        this.plannedCourseRepository = plannedCourseRepository;
        this.prerequisiteService = prerequisiteService;
    }

    @GetMapping("/planner")
    public String planner(Model model) {
        model.addAttribute("programName", "Computer Science Major Concentration (B.A.)");
        model.addAttribute("plannedCourseWarnings", prerequisiteService.getPlannerWarnings());
        model.addAttribute("statuses", PlanStatus.values());
        return "planner";
    }

    @PostMapping("/planner/remove")
    public String removeFromPlanner(@RequestParam Long plannedCourseId, RedirectAttributes redirectAttributes) {
        PlannedCourse plannedCourse = plannedCourseRepository.findById(plannedCourseId).orElseThrow();
        String courseCode = plannedCourse.getCourse().getCode();
        plannedCourseRepository.delete(plannedCourse);
        redirectAttributes.addFlashAttribute("successMessage", courseCode + " was removed from your planner.");
        return "redirect:/planner";
    }

    @PostMapping("/planner/update")
    public String updatePlannedCourse(
            @RequestParam Long plannedCourseId,
            @RequestParam PlanStatus status,
            @RequestParam String semester,
            RedirectAttributes redirectAttributes
    ) {
        if (semester == null || semester.isBlank()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Semester cannot be empty.");
            return "redirect:/planner";
        }

        PlannedCourse plannedCourse = plannedCourseRepository.findById(plannedCourseId).orElseThrow();
        plannedCourse.setStatus(status);
        plannedCourse.setSemester(semester.trim());
        plannedCourseRepository.save(plannedCourse);
        redirectAttributes.addFlashAttribute("successMessage", plannedCourse.getCourse().getCode() + " was updated.");
        return "redirect:/planner";
    }
}
