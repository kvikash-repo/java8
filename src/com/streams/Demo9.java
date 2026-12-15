package com.streams;

import java.util.*;
import java.util.stream.Collectors;

public class Demo9 {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(11,44,6,21,18,3,6);
        Set<Integer> set1 = list1.stream().map(a->a*2).collect(Collectors.toSet());
        System.out.println(set1);

        Set<Integer> set2 = list1.stream().map(a->a*2)
                .collect(Collectors.toCollection(HashSet::new));
        System.out.println(set2);


        List<Integer> list2 = list1.stream().map(a->a*2)
                .collect(Collectors.toCollection(LinkedList::new));
        System.out.println(list2);


    }
}
