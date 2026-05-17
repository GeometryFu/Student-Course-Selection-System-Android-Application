package com.example.studentcourse;

public class Student {
    private String studentId;
    private String name;
    private String gender;
    private int age;
    private String phone;

    public Student() {
    }

    public Student(String studentId, String name, String gender, int age, String phone) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return name + " (" + studentId + ")";
    }
}
