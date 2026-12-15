package com.functionalinterface;


import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class DemoPredicate {
    public static void main(String[] args) {
        /*
            Predicate
         */
        Predicate<Integer> predicate1 = input -> {
            System.out.println("predicate 1---");
            return input>5;
        };
        //Predicate<Integer> p2 = predicate1.negate();
        boolean f = predicate1.negate().test(40);
        Predicate<Integer> predicate2 = input -> input.equals(10);

        System.out.println(predicate1.and(predicate2).test(10));//predicate1 then predicate2

        Predicate<Integer> predicate3 = Predicate.isEqual(5);

        BiPredicate<Integer,Integer> biPredicate= (input1,input2) -> input1>input2;
        System.out.println(biPredicate.test(40,5));


    }
}
