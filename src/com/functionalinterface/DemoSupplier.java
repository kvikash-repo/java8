package com.functionalinterface;


import java.util.function.Supplier;

public class DemoSupplier {
    public static void main(String[] args) {
        Supplier<String> supplier1 = () -> "vikash";
        System.out.println(supplier1.get());
    }
}
