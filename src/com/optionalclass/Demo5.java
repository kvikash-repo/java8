package com.optionalclass;

import java.util.NoSuchElementException;
import java.util.Optional;

public class Demo5 {
    public static void main(String[] args) {

        String s1 = "vikash"; //check with empty as well
        Optional<String> optional = Optional.ofNullable(s1);

        if(optional.isPresent()){
            System.out.println(optional.get());
        }
        System.out.println("----------");

        optional.ifPresent(input -> System.out.println(optional.get()));



    }
}
