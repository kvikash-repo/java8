package com.optionalclass;

import java.util.NoSuchElementException;
import java.util.Optional;

public class Demo4 {
    public static void main(String[] args) {

        String s1 = "vikash"; //check with empty as well
        Optional<Optional<String>> optional = Optional.of(Optional.ofNullable(s1));
        String name  = optional.flatMap(input -> input.map(input1->input1.toUpperCase())).orElse("Name not found");
        System.out.println(name);

        System.out.println("---------");
        String s2 = null;
        Optional<Optional<String>> opt = Optional.of(Optional.ofNullable(s2));
        String name1  = opt.flatMap(input -> input.map(input1->input1.toUpperCase()))
                .orElseGet(()->"Name not found");
        System.out.println(name1);

        System.out.println("-------------");
        String name2  = opt.flatMap(input -> input.map(input1->input1.toUpperCase()))
                .orElseThrow();
        System.out.println(name2);

        String name3  = opt.flatMap(input -> input.map(input1->input1.toUpperCase()))
                .orElseThrow(NoSuchElementException::new);
        System.out.println(name3);









    }
}
