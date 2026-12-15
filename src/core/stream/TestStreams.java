package core.stream;


import java.util.*;
import java.util.stream.Collectors;

public class TestStreams {

    public static void main(String[] args) {
        List<Employee> employees = DataUtil.getAllEmployees();
        Collections.sort(employees, (e1,e2) -> e1.getEid().intValue()-e2.getEid().intValue());
        //employees.stream().forEach(s -> System.out.println(s));

        System.out.println("---------------------------");
        employees.stream().sorted((a,b)->a.getEid().intValue()-b.getEid().intValue())
                .forEach(a -> System.out.println(a));
        //employees.stream().forEach(a -> System.out.println(a));
        System.out.println(employees.stream().findFirst().get());
        System.out.println("-----------------");
        employees.stream().sorted((a,b)->a.getLastname().compareTo(b.getLastname()))
                .forEach(a -> System.out.println(a));
        List<Employee> elist = employees.stream().filter(e -> e.getDepartment()
                .equals("cse")).collect(Collectors.toList());
        System.out.println(elist);
        Map<String,List<Employee>> emap = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(emap);

        //group by department
        Map<String, Long> emap1 = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));

        //department wise salary collection
        Map<String, Double> emap2 = employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment,
                        LinkedHashMap::new,Collectors.summingDouble(Employee::getSalary)));



    }
}
