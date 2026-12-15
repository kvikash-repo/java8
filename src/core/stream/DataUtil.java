package core.stream;

import java.util.Arrays;
import java.util.List;

public class DataUtil {
    public static List<Employee> getAllEmployees(){
        Employee e1= new Employee(212L,"John","key","cse",4432.87);
        Employee e2= new Employee(41L,"Bob","Neymer","electrical",4325.9);
        Employee e3= new Employee(324L,"Alice","j","cse",66666.0);
        Employee e4= new Employee(221L,"steve","smith","civil",2342.3);
        Employee e5= new Employee(23L,"lance","cruise","mechanical",4432.87);
        Employee e6= new Employee(222L,"shane","warne","cse",6543.12);

        return Arrays.asList(e1,e2,e3,e4,e5,e6);

    }
}
