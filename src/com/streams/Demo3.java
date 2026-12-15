package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Demo3 {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,22,9,2,43,8);
        Optional<Integer> optional1 =  myList.stream().findFirst();
        System.out.println(optional1.get());
        Optional<Integer> optional2 = myList.parallelStream().findAny();
        System.out.println(optional2);

        System.out.println("------------");

        Optional<Integer> optional3 =  myList.stream().findAny();
        System.out.println(optional3);
    }
}
