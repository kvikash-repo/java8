package core.stream;


import java.util.*;
import java.util.stream.Collectors;

public class TestStreams1 {

    public static void main(String[] args) {
        List<Employee> employees = DataUtil.getAllEmployees();
        System.out.println(employees);
        //Find the highest-paid employee in each department?
        Map<String, Optional<Employee>> emap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.maxBy((a,b) -> a.getSalary().intValue() - b.getSalary().intValue())));//.forEach((a,b) -> System.out.println(a + "" + b));
        for (Map.Entry<String, Optional<Employee>> entry : emap.entrySet()) {
           // entry.getValue().ifPresent(e -> System.out.println(e.getFirstname()));
        }

        //emap.forEach((a,b) -> System.out.println(b.get().getLastname()));
        //Sort employees by salary in descending order, then pick the top 3?
        employees.stream().sorted((a,b) -> b.getSalary().intValue() - a.getSalary().intValue()).limit(3)
                .forEach(a -> System.out.println(a));

        List<Employee> distinct = employees.stream()
                .collect(Collectors.collectingAndThen(
                        Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(Employee::getEid))),
                        ArrayList::new));



    }
}
