package com.abstractstatic;

public interface Animal {
    int i = 100; //by default public static final
    void display(); //by default public abstract

    default void sleep() { //by default public
        System.out.println("Animals are Sleeping");
    }
    default void run(){
        System.out.println("running");
    }
}
