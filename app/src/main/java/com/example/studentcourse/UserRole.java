package com.example.studentcourse;

public enum UserRole {
    STUDENT("学生"),
    TEACHER("教师");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
