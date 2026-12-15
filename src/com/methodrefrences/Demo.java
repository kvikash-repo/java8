package com.methodrefrences;

public class Demo {
    public static void main(String[] args) {
        Hello h = (a,b) ->{
            return a+b;
        };
        System.out.println(h.test(3,4));

        Hello h1 = MyInteger::sumInteger; //static method reference
        System.out.println(h1.test(5,8));

        Hello h2 = Integer::sum; //built in static method reference
        System.out.println(h2.test(3,4));

        Hello h3 = Integer::max; //any static method reference which matches the signature of
                                // single abstract method
        int max  =h3.test(5,9);

        B b = new B();
        b.show();

        MyInteger myIntegerRef = new MyInteger();
        Hello h4 = myIntegerRef::sumInt; // instance method reference
        int s4 = h4.test(8,9);

        System.out.println("-------------CONSTRUCTOR REFERENCE----------------");
        Hello1 h5 = Course::new; //no clarity which constructor should invoke
        Course c = h5.test(123,"MS","vikash", 23L);
        System.out.println(c);

    }
}
