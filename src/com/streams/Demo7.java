package com.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Demo7 {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(11,44,21,18,3,6);
        list1.stream().sorted(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
        }).forEach(System.out::println);

        System.out.println("------------");
        List<Integer> list2 = Arrays.asList(10,34,1,8,13,16);
        Optional<Integer> optional = list2.stream().max(Integer::compareTo);
        System.out.println(optional.orElseGet(()->100));

    }
}
