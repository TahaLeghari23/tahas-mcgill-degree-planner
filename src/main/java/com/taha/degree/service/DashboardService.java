package com.taha.degree.service;

import com.taha.degree.model.Course;
import com.taha.degree.model.PlanStatus;
import com.taha.degree.model.PlannedCourse;
import com.taha.degree.repository.CourseRepository;
import com.taha.degree.repository.PlannedCourseRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private static final int TARGET_CREDITS = 36;
    private final CourseRepository courseRepository;
    private final PlannedCourseRepository plannedCourseRepository;

    public DashboardService(CourseRepository courseRepository, PlannedCourseRepository plannedCourseRepository) {
        this.courseRepository = courseRepository;
        this.plannedCourseRepository = plannedCourseRepository;
    }

    public DashboardStats getDashboardStats() {
        List<PlannedCourse> plannedCourses = plannedCourseRepository.findAll();

        int completedCredits = plannedCourses.stream()
                .filter(course -> course.getStatus() == PlanStatus.COMPLETED)
                .filter(course -> isEligible(course.getCourse()))
                .mapToInt(course -> course.getCourse().getCredits())
                .sum();

        int selectedCredits = plannedCourses.stream()
                .filter(course -> isEligible(course.getCourse()))
                .mapToInt(course -> course.getCourse().getCredits())
                .sum();

        int requiredSelectedCredits = selectedCreditsForGroup(plannedCourses, "Required");
        int complementarySelectedCredits = plannedCourses.stream()
                .filter(course -> course.getCourse().getCategory().equals("Complementary"))
                .mapToInt(course -> course.getCourse().getCredits())
                .sum();

        return new DashboardStats(
                TARGET_CREDITS,
                completedCredits,
                selectedCredits,
                requiredSelectedCredits,
                complementarySelectedCredits,
                Math.round((completedCredits * 100f) / TARGET_CREDITS)
        );
    }

    public List<Course> getMissingRequiredCourses() {
        Set<String> completedCodes = plannedCourseRepository.findAll().stream()
                .filter(course -> course.getStatus() == PlanStatus.COMPLETED)
                .map(course -> course.getCourse().getCode())
                .collect(Collectors.toSet());

        return courseRepository.findByRequirementGroupOrderByCodeAsc("Required").stream()
                .filter(course -> !completedCodes.contains(course.getCode()))
                .toList();
    }

    public List<PlannedCourse> getNextPlannedCourses() {
        return plannedCourseRepository.findByOrderBySemesterAsc().stream()
                .filter(course -> course.getStatus() != PlanStatus.COMPLETED)
                .sorted(Comparator.comparing(course -> course.getCourse().getCode()))
                .limit(5)
                .toList();
    }

    private int selectedCreditsForGroup(List<PlannedCourse> plannedCourses, String group) {
        return plannedCourses.stream()
                .filter(course -> course.getCourse().getRequirementGroup().equals(group))
                .mapToInt(course -> course.getCourse().getCredits())
                .sum();
    }

    private boolean isEligible(Course course) {
        return !course.getRequirementGroup().equals("Foundation") && !course.getRequirementGroup().equals("Excluded");
    }

    public record DashboardStats(int targetCredits, int completedCredits, int selectedCredits,
                                 int requiredSelectedCredits, int complementarySelectedCredits,
                                 int progressPercent) {
    }
}
