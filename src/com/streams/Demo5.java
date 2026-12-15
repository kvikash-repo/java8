package com.streams;

import java.sql.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Demo5 {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(10,22,9,2,43,8);
        Stream<Integer> evenStream = list1.stream().filter(n -> n%2==0).peek(System.out::println);
        //evenStream.forEach(System.out::println);
        //int[] intArr = {7,11,6,4,21,14};
        //IntStream intStream = Arrays.stream(intArr);

        Integer[] integerArr = new Integer[]{7,11,6,4,21,14};
        Stream<Integer> integerStream = Arrays.stream(integerArr);

        List<Integer> finalList = Stream.concat(evenStream,integerStream).skip(2).limit(8)
                .sorted().collect(Collectors.toList());
        System.out.println(finalList);


    }
}
