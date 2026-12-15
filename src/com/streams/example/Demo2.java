package com.streams.example;

import java.util.Comparator;
import java.util.List;

public class Demo2 {
    public static void main(String[] args) {
        List<Student> students = DataUtil.getStudentList();
        //--get the student list
        //students.forEach(System.out::println);

        //--display student name in asc order
        students.stream().sorted((s1, s2) -> s1.getSname().compareTo(s2.getSname()))
                .map(Student::getSname).forEach(System.out::println);
        System.out.println("----- OR -----");
        students.stream().sorted(new StudentComparator())
                .map(Student::getSname).forEach(System.out::println);
    }
}
