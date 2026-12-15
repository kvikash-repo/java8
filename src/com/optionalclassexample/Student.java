package com.optionalclassexample;

import java.util.Optional;

public class Student {
    private String name;
    private String email;
    private String phone;
    private Optional<Course> course;

    public Student(String name, String email, String phone, Optional<Course> course) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Optional<Course> getCourse() {
        return course;
    }

    public void setCourse(Optional<Course> course) {
        this.course = course;
    }
}
