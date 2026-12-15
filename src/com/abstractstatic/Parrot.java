package com.abstractstatic;

public class Parrot implements Birds{
    //inherited
    @Override
    public void fly(){
        System.out.println("Parrot fly");
        Birds.makeSound();
    }

    //@Override //private methods can't be overridden
    private void walk(){
        System.out.println("Parrot fly");
        Birds.makeSound();
    }
}
