package com.example.studentcourse;

public class Course {
    private String courseId;
    private String courseName;
    private float credits;

    public Course() {
    }

    public Course(String courseId, String courseName, float credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public float getCredits() {
        return credits;
    }

    public void setCredits(float credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return courseName + " (" + courseId + ", " + credits + "学分)";
    }
}
