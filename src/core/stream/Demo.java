package core.stream;

import com.streams.example.DataUtil;
import com.streams.example.Student;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        List<Student> students = DataUtil.getStudentList();

        //find students starts with s
        //students.stream().filter(a -> a.getSname().startsWith("s")).forEach(System.out::println);
        // get the maximum occurance from the list
        List<Integer> integerList = Arrays.asList(23,41,21,42,21,62,21,42,33);
        //integerList.stream().sorted(Integer::compareTo).forEach(System.out::println);
        int maxOccurrence = integerList.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get().getKey();
        //count the length
        List<String> names = Arrays.asList("Bob","Alice","vikash","rahul","vikash");
        Map<Integer,List<String>> namegroup = names.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(namegroup);

        //group by custom property
        /*students.stream().collect(Collectors.groupingBy(Student::getCoursename))
                .entrySet()
                .stream()
                .forEach(s -> System.out.println(s));*/

        // advanced downstream collectors
        //students.stream().collect(Collectors.groupingBy(Student::getCoursename))
        //        .entrySet()
        //        .stream()
        //        .forEach(s -> System.out.println(s.getKey()+" : "+s.getValue().size()));




    }
}
