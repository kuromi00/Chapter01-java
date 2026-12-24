package com.ohgiraffers.section03.constant;

public class App1 {
    public static void main(String[] args) {
        final int AGE;
        AGE=24;
        //AGE=17; //에러발생

        final int max=100;
        //변수와의 구분을 위해 대문자 사용
        final int MAX_SCORE=100;
        final int MIN_SCORE=0;

        System.out.println("최대 점수: "+MAX_SCORE);
        System.out.println("최대 점수: "+MIN_SCORE);
        System.out.println(Math.PI);



    }
}
