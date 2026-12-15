package core.compare;

import java.util.Comparator;

// not advisable. better to use comparable
class Student implements Comparator<Student> {
    int rollNo;
    String name;

    Student() {}  // no-arg constructor for comparator

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    // Comparator logic
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}
