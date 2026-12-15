package com.abstractstatic;

public class Cat implements Animal{
    @Override
    public void display() {
        System.out.println(i);
    }

    @Override
    public void run() {
        //Animal.super.run();  //It helps when same run() is implemented from two interfaces
        System.out.println("Cat is running");
    }
}
