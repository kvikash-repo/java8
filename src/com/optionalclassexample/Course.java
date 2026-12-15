package com.optionalclassexample;

import java.util.Optional;

public class Course {
    private String name;
    private double coursefee;
    private Optional<Trainer> trainer;

    public Course(String name, double coursefee, Optional<Trainer> trainer) {
        this.name = name;
        this.coursefee = coursefee;
        this.trainer = trainer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCoursefee() {
        return coursefee;
    }

    public void setCoursefee(double coursefee) {
        this.coursefee = coursefee;
    }

    public Optional<Trainer> getTrainer() {
        return trainer;
    }

    public void setTrainer(Optional<Trainer> trainer) {
        this.trainer = trainer;
    }
}
