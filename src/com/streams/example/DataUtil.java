package com.streams.example;

import java.util.ArrayList;
import java.util.List;

public class DataUtil {
    public static List<Student> getStudentList(){
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(221,"vikash",998876,"Spring",25000,5000));
        studentList.add(new Student(354,"subhash",765678,"SpringBoot",30000,0));
        studentList.add(new Student(765,"kumar",887659,"Dev-Ops",19000,21000));
        studentList.add(new Student(435,"aaa",8854692,"Microservices",18700,11300));
        studentList.add(new Student(374,"bbb",9965428,"Hibernate",30000,0));
        studentList.add(new Student(163,"ccc",997634,"Core-Java",5000,25000));
        studentList.add(new Student(223,"ddd",997635,"J2EE",4000,26000));
        studentList.add(new Student(220,"rohan",998888,"Spring",24000,6000));
        studentList.add(new Student(987,"John",87690,"SpringBoot",70000,0));
        return studentList;
    }
}
