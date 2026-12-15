package com.optionalclass;

import java.util.Optional;

public class Demo2 {
    public static void main(String[] args) {
        String s = "vikash";
        Optional<String> opt = Optional.ofNullable(s);

        Optional<String> opt1 = opt.filter(input -> input.contains("vik"));
        Optional<String> opt2 = opt.filter(input -> input.contains("kkk"));
        System.out.println(opt1);
        System.out.println(opt2);
        System.out.println("--------------");
        String s1 = null;
        Optional<String> optional = Optional.ofNullable(s1);
        Optional<String> opt3 = optional.map(input ->input );
        Optional<String> opt4 = opt.map(input ->input );
        System.out.println(opt3);
        System.out.println(opt4);






    }
}
