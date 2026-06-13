package com.taha.degree.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class PlannedCourse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Course course;

    @Enumerated(EnumType.STRING)
    private PlanStatus status;

    private String semester;

    public PlannedCourse() {
    }

    public PlannedCourse(Course course, PlanStatus status, String semester) {
        this.course = course;
        this.status = status;
        this.semester = semester;
    }

    public Long getId() {
        return id;
    }

    public Course getCourse() {
        return course;
    }

    public PlanStatus getStatus() {
        return status;
    }

    public void setStatus(PlanStatus status) {
        this.status = status;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }
}
