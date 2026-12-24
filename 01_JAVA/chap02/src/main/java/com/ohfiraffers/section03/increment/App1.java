package com.ohfiraffers.section03.increment;

public class App1 {
    public static void main(String[] args) {
        int num=20;
        num++;
        ++num;

        int num1=10;
        int num3=++num1+5;
        System.out.println("num3 = " + num3);

        int num4=50;
        int num5=num4--+10;
        System.out.println("num5 = " + num5);

        int a=3;
        int b=++a+5;
        int c=b--+a+1;
        int r=(a++)+(b--)-(--c);

        System.out.println("r = " + r);

    }
}
