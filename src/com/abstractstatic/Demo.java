package com.abstractstatic;

public class Demo {
    public static void main(String[] args) {
        Cat myCat = new Cat();
        myCat.display();
        myCat.run();

        Birds bSpecies = new Species();
        bSpecies.sleep();

        Species mySpecies = new Species();
        mySpecies.makeNoise();


    }
}
