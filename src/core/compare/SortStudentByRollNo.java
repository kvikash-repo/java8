package core.compare;

import java.util.Comparator;

// sort by name
class SortStudentByRollNo implements Comparator<Student> {

    // Comparator logic
    @Override
    public int compare(Student s1, Student s2) {
        return s1.rollNo - s2.rollNo;
    }
}
