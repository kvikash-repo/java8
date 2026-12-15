package com.lambda;

public class Demo {
    public static void main(String[] args) {
        //Hello h = ()-> System.out.println("show hello");
        Hello h = (a,b)->{
            System.out.println("Sum :"+(a+b));
        };
        h.show(2,3);
        h.display();
    }
}
