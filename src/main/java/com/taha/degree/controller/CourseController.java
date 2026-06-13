package com.taha.degree.controller;

import com.taha.degree.model.Course;
import com.taha.degree.model.PlanStatus;
import com.taha.degree.model.PlannedCourse;
import com.taha.degree.repository.CourseRepository;
import com.taha.degree.repository.PlannedCourseRepository;
import com.taha.degree.service.PrerequisiteService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CourseController {
    private final CourseRepository courseRepository;
    private final PlannedCourseRepository plannedCourseRepository;
    private final PrerequisiteService prerequisiteService;

    public CourseController(
            CourseRepository courseRepository,
            PlannedCourseRepository plannedCourseRepository,
            PrerequisiteService prerequisiteService
    ) {
        this.courseRepository = courseRepository;
        this.plannedCourseRepository = plannedCourseRepository;
        this.prerequisiteService = prerequisiteService;
    }

    @GetMapping("/courses")
    public String courses(@RequestParam(required = false, defaultValue = "") String search, Model model) {
        List<Course> courses = courseRepository.findByOrderByCodeAsc();
        if (!search.isBlank()) {
            String term = search.toLowerCase();
            courses = courses.stream()
                    .filter(course -> course.getCode().toLowerCase().contains(term)
                            || course.getTitle().toLowerCase().contains(term)
                            || course.getRequirementGroup().toLowerCase().contains(term))
                    .toList();
        }

        model.addAttribute("programName", "Computer Science Major Concentration (B.A.)");
        model.addAttribute("courses", courses);
        model.addAttribute("courseWarnings", prerequisiteService.getCourseWarningTextByCourseId(courses));
        model.addAttribute("search", search);
        return "courses";
    }

    @PostMapping("/courses/add")
    public String addCourseToPlanner(@RequestParam Long courseId, RedirectAttributes redirectAttributes) {
        Course course = courseRepository.findById(courseId).orElseThrow();

        boolean alreadyPlanned = plannedCourseRepository.findByCourseId(courseId).isPresent();
        boolean isExcluded = course.getRequirementGroup().equals("Excluded");

        if (alreadyPlanned) {
            redirectAttributes.addFlashAttribute("errorMessage", course.getCode() + " is already in your planner.");
            return "redirect:/courses";
        }

        if (isExcluded) {
            redirectAttributes.addFlashAttribute("errorMessage", course.getCode() + " cannot be added because it is not eligible for this program.");
            return "redirect:/courses";
        }

        if (!alreadyPlanned && !isExcluded) {
            plannedCourseRepository.save(new PlannedCourse(course, PlanStatus.PLANNED, "Unscheduled"));
        }

        redirectAttributes.addFlashAttribute("successMessage", course.getCode() + " was added to your planner.");
        return "redirect:/courses";
    }
}
