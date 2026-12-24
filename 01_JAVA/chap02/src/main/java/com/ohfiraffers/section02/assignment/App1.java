package com.ohfiraffers.section02.assignment;

class sub1 {
    static int A;
}

class sub2 extends sub1 {
    static int A;
}

public class App1 {
    public static void main(String[] args) {
        int B=sub1.A;
        B=10;
        System.out.println("B = " + B);
        
        B+=3;
        System.out.println("B = " + B);
        
        sub1 x=new sub2();
        x.A=20;
        System.out.println("x = " + x);
    }
}
