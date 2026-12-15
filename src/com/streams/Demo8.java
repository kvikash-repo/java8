package com.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Demo8 {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(11,44,21,18,3,6);
        int sumList = list1.stream().reduce(0,(n1,n2) -> n1+n2);
        System.out.println(sumList);
        int sumList1 = list1.stream().reduce(0, Integer::sum);// lambda replace with method reference
        System.out.println(sumList1);


        int multiply = list1.stream().reduce(1,(n1,n2) -> n1*n2);
        System.out.println(multiply);
        Integer lastElement = list1.stream().reduce((n1,n2) -> n2).orElse(-1);
        System.out.println(lastElement);


    }
}
