package com.management_edupath.model;

import java.time.LocalDate;

public class Course {
    private String id;
    private String name;
    private String level;
    private Double tuitionFee;
    private String description;
    private String instructor;
    private String duration;
    private LocalDate startDate;
    private int studentCount;

    public Course() {
    }

    public Course(String id, String name, String level, Double tuitionFee, String description, String instructor, String duration, LocalDate startDate, int studentCount) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.tuitionFee = tuitionFee;
        this.description = description;
        this.instructor = instructor;
        this.duration = duration;
        this.startDate = startDate;
        this.studentCount = studentCount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(Double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public boolean isFull() {
        return this.studentCount >= 20; // Assuming 20 is the max capacity
    }
}
