package core.compare;

import java.util.Comparator;

// sort by name
class SortStudentByName implements Comparator<Student> {

    // Comparator logic
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}
