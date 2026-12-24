package com.ohgiraffers.sec01.conditional;

import java.util.Scanner;

public class App1 {
    /**
     * 실행용 클래스
     * 실제 가능한 것은 외부 클래스에 작성하고
     *
     */

    public void tSS() {
        Scanner sc=new Scanner(System.in);
        System.out.print("점수 하나 입력:");
        int input=sc.nextInt();

//        if (input%2==0)
//            System.out.println("짝수입니다");
//        else
//            System.out.println("홀수입니다");
        String inputres= (input%2==0? "입력한 정수는 짝수입니다." : "입력한 정수는 홀수입니다.");
        System.out.println(inputres);
    }

    public void tSS2() {
        Scanner sc=new Scanner(System.in);
        System.out.print("점수 하나 입력:");
        int input=sc.nextInt();

        String inputres= (input>=90? "90점대입니다." :
                                (input>=80? "80점대입니다" :
                                (input>=70? "70점대입니다." :
                                (input>=60? "60점대입니다.":"꽝입니다."))));
        System.out.println(inputres);
    }

    //중첩 if문
    public void tNIS() {
        Scanner sc=new Scanner(System.in);
        System.out.print("정수하나입력:");
        int input=sc.nextInt();

        if (input>0) {
            if (input % 1 == 1) {
                System.out.println("홀수입니다");
            }
        }
    }

}