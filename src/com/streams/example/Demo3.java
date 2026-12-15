package com.streams.example;

import java.util.List;

public class Demo3 {
    public static void main(String[] args) {
        List<Student> students = DataUtil.getStudentList();
        //--get the student list
        //students.forEach(System.out::println);

        //--display student name in asc order and who has to pay the feebal

        /*students.stream().filter(student -> student.getFeebal()>0)
                .sorted(new StudentComparator())
                .map(Student::getSname).forEach(System.out::println);
*/
        //--display student name in asc order and who has to pay the feebal>=2000
        // and add 1000 to all of them
        // store in another list

        students.stream().filter(student -> student.getFeebal()>13000)
                .peek(student -> student.setFeebal(student.getFeebal()+1000))
                .sorted(new StudentComparator())
                .map(st -> st.getSname()+" - "+st.getFeebal()).forEach(System.out::println);
    }
}
