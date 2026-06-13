package com.taha.degree.config;

import com.taha.degree.model.Course;
import com.taha.degree.model.PlanStatus;
import com.taha.degree.model.PlannedCourse;
import com.taha.degree.repository.CourseRepository;
import com.taha.degree.repository.PlannedCourseRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final CourseRepository courseRepository;
    private final PlannedCourseRepository plannedCourseRepository;

    public DataSeeder(CourseRepository courseRepository, PlannedCourseRepository plannedCourseRepository) {
        this.courseRepository = courseRepository;
        this.plannedCourseRepository = plannedCourseRepository;
    }

    @Override
    public void run(String... args) {
        if (courseRepository.count() > 0) {
            return;
        }

        courseRepository.saveAll(List.of(
                course("COMP 202", "Foundations of Programming", 3, "Required", "Required", null),
                course("COMP 206", "Introduction to Software Systems", 3, "Required", "Required", "COMP 202"),
                course("COMP 250", "Introduction to Computer Science", 3, "Required", "Required", "COMP 202"),
                course("COMP 251", "Algorithms and Data Structures", 3, "Required", "Required", "COMP 250"),
                course("COMP 273", "Introduction to Computer Systems", 3, "Required", "Required", "COMP 250"),
                course("MATH 240", "Discrete Structures", 3, "Required", "Required", null),
                course("MATH 133", "Linear Algebra and Geometry", 3, "Foundation", "Foundation", null),
                course("MATH 140", "Calculus 1", 3, "Foundation", "Foundation", null),
                course("MATH 141", "Calculus 2", 4, "Foundation", "Foundation", "MATH 140"),
                course("MATH 323", "Probability", 3, "Complementary", "Group A", "MATH 141"),
                course("MATH 223", "Linear Algebra", 3, "Complementary", "Group B", "MATH 133"),
                course("COMP 330", "Theory of Computation", 3, "Complementary", "Group C", "COMP 251"),
                course("COMP 303", "Software Design", 3, "Complementary", "Group D", "COMP 250"),
                course("COMP 307", "Principles of Web Development", 3, "Complementary", "Advanced COMP Option", "COMP 206, COMP 250"),
                course("COMP 310", "Operating Systems", 3, "Complementary", "Advanced COMP Option", "COMP 251, COMP 273"),
                course("COMP 370", "Introduction to Data Science", 3, "Complementary", "Advanced COMP Option", "COMP 250, MATH 133"),
                course("COMP 396", "Undergraduate Research Project", 3, "Not Eligible", "Excluded", null),
                course("COMP 424", "Artificial Intelligence", 3, "Complementary", "Advanced COMP Option", "COMP 251"),
                course("COMP 551", "Applied Machine Learning", 4, "Complementary", "Advanced COMP Option", "COMP 251, MATH 323")
        ));

        plannedCourseRepository.saveAll(List.of(
                planned("MATH 133", PlanStatus.COMPLETED, "Fall 2025"),
                planned("MATH 140", PlanStatus.COMPLETED, "Fall 2025"),
                planned("COMP 202", PlanStatus.COMPLETED, "Fall 2025"),
                planned("MATH 141", PlanStatus.IN_PROGRESS, "Winter 2026"),
                planned("COMP 206", PlanStatus.IN_PROGRESS, "Winter 2026"),
                planned("COMP 250", PlanStatus.IN_PROGRESS, "Winter 2026"),
                planned("COMP 251", PlanStatus.PLANNED, "Fall 2026"),
                planned("COMP 273", PlanStatus.PLANNED, "Fall 2026")
        ));
    }

    private Course course(String code, String title, int credits, String category, String group, String prerequisites) {
        return new Course(code, title, credits, category, group, prerequisites);
    }

    private PlannedCourse planned(String courseCode, PlanStatus status, String semester) {
        Course course = courseRepository.findByCode(courseCode).orElseThrow();
        return new PlannedCourse(course, status, semester);
    }
}
