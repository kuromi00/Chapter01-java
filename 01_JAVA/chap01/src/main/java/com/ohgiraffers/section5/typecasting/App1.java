package com.ohgiraffers.section5.typecasting;

public class App1 {
    public static void main(String[] args) {
//        자동 형변환
        byte bnum=1;
        short snum=bnum;

        int i1=10;
        long l1=i1;

        System.out.println(l1);

        int i2=20;
        long l2=100L;
        long r2=i1+i2+l2;
        //20+100L=20L+100L
        System.out.println(r2);

        int i3=100;
        float f3=1.5f;
        float r3=i3+f3;
//        100+1.5f=100f+1.5f
        System.out.println(r3);

//        long=8B, float=4B
        long l4=200l;
        float f4=l4;
        System.out.println(l4);
        
        char ch5='가';
        int inum5=ch5;
        System.out.println("inum5 = " + inum5);

//        boolean은 논리형으로써 숫자 타입의 형변환 규칙에서 제외


    }
}
