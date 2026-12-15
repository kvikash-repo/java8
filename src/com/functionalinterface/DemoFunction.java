package com.functionalinterface;


import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class DemoFunction {
    public static void main(String[] args) {
        /*
            Function,UnaryOperator, BiFunction
         */
        Function<String,String> function1 = String::toUpperCase; //method reference
        System.out.println(function1.apply("vikash"));
        Function<String,String> function2 = input -> input+"kumar";
        System.out.println(function1.compose(function2).apply("vikash"));
        System.out.println(function1.andThen(function2).apply("vikash"));

        Function<String,String> function3 = Function.identity();
        System.out.println(function3.apply("Ram"));

        UnaryOperator<String> unaryOperator1 = input -> input.toUpperCase();

        BiFunction<String,String,String> biFunction1= (input1,input2) -> input1.concat(input2);

        BinaryOperator<String> binaryOperator1 = (input1,input2) -> input1.concat(input2);

    }
}
