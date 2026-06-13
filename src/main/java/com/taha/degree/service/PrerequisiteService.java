package com.taha.degree.service;

import com.taha.degree.model.Course;
import com.taha.degree.model.PlanStatus;
import com.taha.degree.model.PlannedCourse;
import com.taha.degree.repository.PlannedCourseRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PrerequisiteService {
    private final PlannedCourseRepository plannedCourseRepository;

    public PrerequisiteService(PlannedCourseRepository plannedCourseRepository) {
        this.plannedCourseRepository = plannedCourseRepository;
    }

    public List<PlannedCourseWarning> getPlannerWarnings() {
        List<PlannedCourse> plannedCourses = plannedCourseRepository.findByOrderBySemesterAsc();
        Set<String> completedCourseCodes = plannedCourses.stream()
                .filter(plannedCourse -> plannedCourse.getStatus() == PlanStatus.COMPLETED)
                .map(plannedCourse -> plannedCourse.getCourse().getCode())
                .collect(Collectors.toSet());

        return plannedCourses.stream()
                .map(plannedCourse -> new PlannedCourseWarning(
                        plannedCourse,
                        findMissingPrerequisites(plannedCourse, completedCourseCodes)
                ))
                .toList();
    }

    public long countPlannerWarnings() {
        return getPlannerWarnings().stream()
                .filter(PlannedCourseWarning::hasWarnings)
                .count();
    }

    public Map<Long, String> getCourseWarningTextByCourseId(List<Course> courses) {
        Set<String> completedCourseCodes = plannedCourseRepository.findByOrderBySemesterAsc().stream()
                .filter(plannedCourse -> plannedCourse.getStatus() == PlanStatus.COMPLETED)
                .map(plannedCourse -> plannedCourse.getCourse().getCode())
                .collect(Collectors.toSet());

        return courses.stream()
                .collect(Collectors.toMap(
                        Course::getId,
                        course -> String.join(", ", findMissingPrerequisites(course.getPrerequisites(), completedCourseCodes))
                ));
    }

    private List<String> findMissingPrerequisites(PlannedCourse plannedCourse, Set<String> completedCourseCodes) {
        if (plannedCourse.getStatus() == PlanStatus.COMPLETED) {
            return List.of();
        }

        return findMissingPrerequisites(plannedCourse.getCourse().getPrerequisites(), completedCourseCodes);
    }

    private List<String> findMissingPrerequisites(String prerequisites, Set<String> completedCourseCodes) {
        if (prerequisites == null || prerequisites.isBlank()) {
            return List.of();
        }

        return Arrays.stream(prerequisites.split(","))
                .map(String::trim)
                .filter(prerequisite -> !prerequisite.isBlank())
                .filter(prerequisite -> !completedCourseCodes.contains(prerequisite))
                .toList();
    }

    public record PlannedCourseWarning(PlannedCourse plannedCourse, List<String> missingPrerequisites) {
        public boolean hasWarnings() {
            return !missingPrerequisites.isEmpty();
        }

        public String warningText() {
            return String.join(", ", missingPrerequisites);
        }
    }
}
