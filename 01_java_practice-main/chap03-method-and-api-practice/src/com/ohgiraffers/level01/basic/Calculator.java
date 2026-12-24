package com.ohgiraffers.level01.basic;

public class Calculator {
        public void checkMethod() {
            System.out.println("메소드 호출 확인");
        }
        public void sumTwoNumber(int a, int b) {
            System.out.println("10과 20의 합 : "+(a+b));
        }
        public void minusTwoNumber(int a, int b) {
            System.out.println("10과 20의 차 : "+(a-b));
        }
        public void multiTwoNumber(int a, int b) {
            System.out.println("10과 20의 곱 : "+(a*b));
        }
        public void divideTwoNumber(int a, int b) {
            System.out.println("10과 20의 나눈 후 몫 : "+(a/b));
        }

}
