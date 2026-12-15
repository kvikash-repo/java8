package com.streams.example;

import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        List<Student> students = DataUtil.getStudentList();
        //--get the student list
        //students.forEach(System.out::println);

        //--display courses opted
        //students.stream().map(student -> student.getCoursename()).forEach(c -> System.out.println(c));

        //--display the student who has to pay the fee bal
        students.stream().filter(stu -> stu.getFeebal()>0)
                .map(Student::getSname)
                .forEach(System.out::println);

    }
}
