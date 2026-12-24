package com.ohgiraffers.sec02.loop;

import java.util.Scanner;

public class C_while {
    public void While() {
//        for (int i=0; i<10; i++) {
//            System.out.println(i);
//        }
        int i=0;
        while(i<10) {
            System.out.println("i="+i);
            i++;
        }
        //키보드로 문자열을 입력받아서 그대로 출력하기
        //다만 exit가 입력되면 반복 종료

    }
    public void WhileExample() {
        Scanner sc=new Scanner(System.in);
        String s="";    //입력받은 문자열을 저장할 변수 설정 및 초기화

        //string.equals(String other):문자열 값 비교
        while (!s.equals("exit")) {

            System.out.print("문자열 입력:");
            s = sc.nextLine();
            System.out.println("입력받은 문자열:\"" + s + "\" ");
            //문자 그대로 인식
        }


    }

    /**
     * do-while문
     */
    public void doWhileExample2() {
        Scanner sc=new Scanner(System.in);
        String s="exit";    //입력받은 문자열을 저장할 변수 설정 및 초기화

        //string.equals(String other):문자열 값 비교
        do {

            //do-while:최소 1회 반복을 보장하는 반복문
            System.out.print("문자열 입력:");
            s = sc.nextLine();
            System.out.println("입력받은 문자열:\"" + s + "\" ");
            //문자 그대로 인식
        } while (!s.equals("exit"));
        System.out.println("프로그램 종료");
    }
}
