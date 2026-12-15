package com.optionalclass;

import java.util.Optional;

public class Demo1 {
    public static void main(String[] args) {
        Optional<String> opt = Optional.empty();
        System.out.println(opt);
        Optional<String> opt1 = Optional.of("vikash");
        System.out.println(opt1.get());
        String s = "vikash";
        Optional<String> opt3 = Optional.ofNullable(s);
        System.out.println(opt3);
        String s1 = null;
        Optional<String> opt4 = Optional.ofNullable(s1);
        System.out.println(opt4);



    }
}
