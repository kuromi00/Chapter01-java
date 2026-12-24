package com.ohgiraffers.section5.typecasting;

public class App2 {
    public static void main(String[] args) {
        // 강제형변환
        // 변수명 또는 리터럴 앞에 자료형 형식으로 강제로 바꾸고자 하는 타입을 지정하는 방법
        //강제 형변환시 값의 범위가 다를 경우 데이터손실이 발생가능함
        //데이터 손실을 활용하는 방법
        //소수점버림
        
        //정수끼리강제형변환
        long l1=100l;
        System.out.println("l1 = " + l1);
        int i1=(int)l1; //l1을 정수형으로 변환하라고 컴파일러에게알림
        System.out.println("i1 = " + i1);   
        short s1=(short)i1;
        byte b1=(byte)s1;
        
        //실수끼리강제형변환시 데이터손실이 발생가능함
        double d2=0.12345121334265;
        System.out.println("d2 = " + d2);


        float f2=(float)d2;
        System.out.println("f2 = " + f2);
        
        //정수연산시 데이터손실
        int i3=317;
        System.out.println(Integer.toBinaryString(i3));
        byte b3=(byte)i3;   //8비트까지만 인식되어 데이터 손실이 발생
        System.out.println("b3 = " + b3);
        
        double d4=123.5567890;
        System.out.println("(int)d4 = " + (int)d4);
        
        int i5=99;
        char ch5=(char)i5;
        System.out.println("ch5 = " + ch5);

        System.out.println((int)'Z');


    }
}
