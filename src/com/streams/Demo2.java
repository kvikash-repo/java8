package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo2 {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,22,9,2,43,8);
        List<Integer> myList1 =  myList.stream().filter(n -> n%2 ==0)
                .collect(Collectors.toList());
        System.out.println(myList1);
        List<Integer> myList2 = myList.parallelStream().filter(n->n%2==0)
                .collect(Collectors.toList());
        System.out.println(myList2);

    }
}
