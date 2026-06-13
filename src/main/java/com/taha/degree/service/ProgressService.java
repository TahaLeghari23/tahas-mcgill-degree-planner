package com.taha.degree.service;

import com.taha.degree.model.Course;
import com.taha.degree.model.PlanStatus;
import com.taha.degree.model.PlannedCourse;
import com.taha.degree.repository.CourseRepository;
import com.taha.degree.repository.PlannedCourseRepository;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ProgressService {
    private static final int TARGET_CREDITS = 36;
    private static final int REQUIRED_TARGET = 18;
    private static final int COMPLEMENTARY_TARGET = 18;

    private final CourseRepository courseRepository;
    private final PlannedCourseRepository plannedCourseRepository;

    public ProgressService(CourseRepository courseRepository, PlannedCourseRepository plannedCourseRepository) {
        this.courseRepository = courseRepository;
        this.plannedCourseRepository = plannedCourseRepository;
    }

    public ProgressReport getProgressReport() {
        List<PlannedCourse> plannedCourses = plannedCourseRepository.findAll();

        int completedCredits = creditsForStatus(plannedCourses, PlanStatus.COMPLETED);
        int inProgressCredits = creditsForStatus(plannedCourses, PlanStatus.IN_PROGRESS);
        int plannedCredits = creditsForStatus(plannedCourses, PlanStatus.PLANNED);
        int requiredCredits = creditsForRequirementGroup(plannedCourses, "Required");
        int complementaryCredits = plannedCourses.stream()
                .filter(plannedCourse -> plannedCourse.getCourse().getCategory().equals("Complementary"))
                .mapToInt(plannedCourse -> plannedCourse.getCourse().getCredits())
                .sum();

        return new ProgressReport(
                TARGET_CREDITS,
                completedCredits,
                inProgressCredits,
                plannedCredits,
                requiredCredits,
                complementaryCredits,
                percentage(completedCredits, TARGET_CREDITS),
                percentage(requiredCredits, REQUIRED_TARGET),
                percentage(complementaryCredits, COMPLEMENTARY_TARGET)
        );
    }

    public List<GroupProgress> getGroupProgress() {
        List<PlannedCourse> plannedCourses = plannedCourseRepository.findAll();

        return List.of(
                groupProgress("Group A", plannedCourses),
                groupProgress("Group B", plannedCourses),
                groupProgress("Group C", plannedCourses),
                groupProgress("Group D", plannedCourses),
                groupProgress("Advanced COMP Option", plannedCourses)
        );
    }

    public List<Course> getRemainingRequiredCourses() {
        Set<String> completedCodes = plannedCourseRepository.findAll().stream()
                .filter(plannedCourse -> plannedCourse.getStatus() == PlanStatus.COMPLETED)
                .map(plannedCourse -> plannedCourse.getCourse().getCode())
                .collect(Collectors.toSet());

        return courseRepository.findByRequirementGroupOrderByCodeAsc("Required").stream()
                .filter(course -> !completedCodes.contains(course.getCode()))
                .toList();
    }

    private GroupProgress groupProgress(String groupName, List<PlannedCourse> plannedCourses) {
        int selectedCredits = creditsForRequirementGroup(plannedCourses, groupName);
        return new GroupProgress(groupName, selectedCredits, percentage(selectedCredits, 3));
    }

    private int creditsForStatus(List<PlannedCourse> plannedCourses, PlanStatus status) {
        return plannedCourses.stream()
                .filter(plannedCourse -> plannedCourse.getStatus() == status)
                .filter(plannedCourse -> isEligible(plannedCourse.getCourse()))
                .mapToInt(plannedCourse -> plannedCourse.getCourse().getCredits())
                .sum();
    }

    private int creditsForRequirementGroup(List<PlannedCourse> plannedCourses, String requirementGroup) {
        return plannedCourses.stream()
                .filter(plannedCourse -> plannedCourse.getCourse().getRequirementGroup().equals(requirementGroup))
                .mapToInt(plannedCourse -> plannedCourse.getCourse().getCredits())
                .sum();
    }

    private boolean isEligible(Course course) {
        return !course.getRequirementGroup().equals("Foundation") && !course.getRequirementGroup().equals("Excluded");
    }

    private int percentage(int value, int target) {
        if (target == 0) {
            return 0;
        }

        return Math.min(100, Math.round((value * 100f) / target));
    }

    public record ProgressReport(
            int targetCredits,
            int completedCredits,
            int inProgressCredits,
            int plannedCredits,
            int requiredCredits,
            int complementaryCredits,
            int totalPercent,
            int requiredPercent,
            int complementaryPercent
    ) {
    }

    public record GroupProgress(String name, int selectedCredits, int percent) {
        public String statusText() {
            return selectedCredits >= 3 ? "Satisfied" : "Needs one course";
        }
    }
}
