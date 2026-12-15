package com.optionalclassexample;

import java.util.Optional;

public class Demo {
    public static void main(String[] args) {
        /* check with email as null */
        Trainer trainer = new Trainer("vikash","vikash.jvs@gmail.com","9999");
        Optional<Trainer> optTrainer = Optional.ofNullable(trainer);

        Course course = new Course("DevOps",4000.0,optTrainer);
        Optional<Course> optCourse = Optional.ofNullable(course);
        Student student = new Student("Veda","veda@gmail.com","888",optCourse);

        // Optional<Trainer> trainer1 = student.getCourse().flatMap(Course::getTrainer);
        //String email = trainer1.map(Trainer::getEmail).orElseGet(()->"Email not found");

        String trainerEmail = student.getCourse()
                .flatMap(mycourse -> mycourse.getTrainer()
                        .map(mytrainer -> mytrainer.getEmail()))
                .orElseGet(()->"Email not found");

        System.out.println(trainerEmail);

    }
}
