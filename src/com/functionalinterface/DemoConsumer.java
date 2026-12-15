package com.functionalinterface;


import java.util.function.*;

public class DemoConsumer {
    public static void main(String[] args) {
        Consumer<String> consumer1 = input -> System.out.println(input);
        consumer1.accept("vikash");
        Consumer<String> consumer2 = input -> System.out.println(input.toUpperCase());
        consumer1.andThen(consumer2).accept("kumar");

    }
}
