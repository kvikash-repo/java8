package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo4 {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(10,22,9,2,43,8);
        List<Integer> list2 = Arrays.asList(7,11,6,4,21,14);
        List<List<Integer>> finalList = Stream.of(list1,list2)
                .collect(Collectors.toList());
        System.out.println(finalList);
        System.out.println("--------");
        finalList.stream()
                .flatMap(n -> n.stream().map(a -> a*a))
                .forEach(System.out::println);


    }
}
