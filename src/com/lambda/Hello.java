package com.lambda;

@FunctionalInterface
public interface Hello {
    int i=100;
    void show(int a, int b); //only one abstract method
    default void display(){
        System.out.println("Hello Display");
    }
}
