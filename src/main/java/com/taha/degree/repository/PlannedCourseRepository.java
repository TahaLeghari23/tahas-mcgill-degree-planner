package com.taha.degree.repository;

import com.taha.degree.model.PlannedCourse;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlannedCourseRepository extends JpaRepository<PlannedCourse, Long> {
    List<PlannedCourse> findByOrderBySemesterAsc();

    Optional<PlannedCourse> findByCourseId(Long courseId);
}
