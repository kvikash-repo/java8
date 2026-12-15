package com.methodrefrences;

public class B extends A{
    int y=20;
    public void show(){
        //anonymous method
        Hello h =(a,b)->{
          int sum = a+b;
          //sum = sum+x+y
          sum = sum+super.x+this.y;
          return sum;
        };
        int s = h.test(5,5);
        System.out.println(s);

        //anonymous inner class
        Hello h1 = new Hello() {
            @Override
            public int test(int a, int b) {
                int sum = a+b+B.super.x+y; //here this.y will refer to h1 scope only
                return sum;
            }
        };

    }
}
