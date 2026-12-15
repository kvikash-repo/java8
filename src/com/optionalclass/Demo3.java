package com.optionalclass;

import java.util.Optional;

public class Demo3 {
    public static void main(String[] args) {

        String s1 = "vikash"; //check with empty as well
        Optional<Optional<String>> optional = Optional.of(Optional.ofNullable(s1));
        Optional<Optional<String>> opt1 = optional.map(input -> input);
        Optional<String> opt2 = optional.flatMap(input ->input );
        System.out.println(opt1);
        System.out.println(opt2);

        System.out.println("------------");

        Optional<Optional<String>> opt3 = optional.map(input -> input.map(input1->input1.toUpperCase()));
        System.out.println(opt3);
        Optional<String> opt4 = optional.flatMap(input -> input.map(input1->input1.toUpperCase()));
        System.out.println(opt4);
        //String name  = optional.flatMap(input -> input.map(input1->input1.toUpperCase())).orElse("Name not found.");
        String name  = optional.flatMap(input -> input.map(input1->input1.toUpperCase())).get();

        System.out.println(name);







    }
}
