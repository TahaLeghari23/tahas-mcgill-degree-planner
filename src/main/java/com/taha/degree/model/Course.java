package com.taha.degree.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int credits;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private String requirementGroup;

    private String prerequisites;

    public Course() {
    }

    public Course(String code, String title, int credits, String category, String requirementGroup, String prerequisites) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.category = category;
        this.requirementGroup = requirementGroup;
        this.prerequisites = prerequisites;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public String getCategory() {
        return category;
    }

    public String getRequirementGroup() {
        return requirementGroup;
    }

    public String getPrerequisites() {
        return prerequisites;
    }
}
