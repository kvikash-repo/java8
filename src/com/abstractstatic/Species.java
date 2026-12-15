package com.abstractstatic;

public class Species implements Animal,Birds{
    @Override
    public void display() {

    }

    @Override
    public void sleep() {
        Animal.super.sleep();
        Birds.super.sleep();
    }

    @Override
    public void run() {
        Animal.super.run();
    }

    @Override
    public void fly() {
        Birds.super.fly();
    }

    public void makeNoise(){
        Birds.makeSound();
    }
}
