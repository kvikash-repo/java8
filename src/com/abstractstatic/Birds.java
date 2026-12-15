package com.abstractstatic;

public interface Birds {
    default void fly(){
        System.out.println("fly");
    }

    default void sleep(){
        System.out.println("Birds are sleeping");
    }

    private void walk() {

    }

    //it can not be overridden, it can only be inherited
    static void makeSound(){
        System.out.println("Birds are chirping");
    }
}
