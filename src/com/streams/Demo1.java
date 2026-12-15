package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo1 {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,22,9,2,43,8);
        List<Integer> myList1 =  myList.stream().filter(n -> n%2 ==0)
                .peek(System.out::println)
                .sorted()
                .collect(Collectors.toList());
        System.out.println(myList1);
        System.out.println("---------");
        Stream<Integer> mystream = myList.stream().skip(2).limit(3).map(n->n*n);
        mystream.forEach(System.out::println);

    }
}
