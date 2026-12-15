package core.compare;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        Student s1= new Student(23,"vikash");
        Student s2 = new Student(43,"subhash");
        Student s3 = new Student(12,"rahul");
        List<Student> students = Arrays.asList(s1,s2,s3);
        Collections.sort(students,new Student()); // avoid single responsibility principle of student  class
        students.forEach((s)-> System.out.println(s.name));

        //uses comparable instead of comparator
        MyStudent s4= new MyStudent(23,"vikash");
        MyStudent s5 = new MyStudent(43,"subhash");
        MyStudent s6 = new MyStudent(12,"rahul");
        List<MyStudent> myStudents = Arrays.asList(s4,s5,s6);
        Collections.sort(myStudents);
        students.forEach(s -> System.out.println(s.name));

        System.out.println("-----------"); // uses comparator
        Collections.sort(students,new SortStudentByName());
        students.forEach(s -> System.out.println(s.name));
        Collections.sort(students,new SortStudentByRollNo());
        students.forEach(s -> System.out.println(s.rollNo));


    }
}

