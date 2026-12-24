package com.ohgiraffers.section04.overflow;

public class App1 {
    public static void main(String[] args) {
        //초기화 외 연산 수행 시 저장되는 값이 변수 값의 범위를 초과할 때 발생하는 현상
        //byte 자료형 bnum이라는 변수를 선언하고 127 값으로 초기화
        byte bnum=127;
        System.out.println("bnum = " + bnum);
        bnum++;
        System.out.println(bnum);
        byte bnum2=-128;
        System.out.println(bnum2);
        bnum2--;
        System.out.println(bnum2);
        //오버플로우 발생 여부는 연산 후에만(프로그램 실행 중)알 수 잇기 때문에 처음 코드를 작성할때 저장되는 값의 범위를 잘 예측해야함

    }
}
