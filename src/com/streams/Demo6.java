package com.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Demo6 {
    public static void main(String[] args) {

        Stream<Integer> mystream1 = Stream.generate(() -> new Random().nextInt(50))
                .limit(5);
        mystream1.forEach(System.out::println);

        System.out.println("--------------");
        Stream<Integer> mystream2 = Stream.iterate(2,n->n*n).limit(5);
        mystream2.forEach(System.out::println);

        System.out.println("--------------");
        Stream<Integer> mystream3 = Stream.iterate(2,n->n%2==0,n->n*2).limit(5);
        mystream3.forEach(System.out::println);




    }
}
