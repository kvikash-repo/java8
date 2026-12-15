package com.methodrefrences;

public class Course {
    private int courseId;
    private String courseName;
    private String trainer;
    private Long courseFee;

    public Course() {}

    public Course(String courseName, String trainer, Long courseFee) {
        this.courseName = courseName;
        this.trainer = trainer;
        this.courseFee = courseFee;
    }

    public Course(int courseId, String courseName, String trainer, Long courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.trainer = trainer;
        this.courseFee = courseFee;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public Long getCourseFee() {
        return courseFee;
    }

    public void setCourseFee(Long courseFee) {
        this.courseFee = courseFee;
    }

    @Override
    public String toString() {
        return "Course{" + courseId +'\''+ courseName + '\''+ trainer + '\'' + + courseFee +
                '}';
    }
}
