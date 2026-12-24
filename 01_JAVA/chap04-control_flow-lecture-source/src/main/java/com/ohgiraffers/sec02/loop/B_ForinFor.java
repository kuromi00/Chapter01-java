package com.ohgiraffers.sec02.loop;

import java.util.Scanner;

public class B_ForinFor {
    public void printTable() {

        for (int i=1; i<=3; i++) {
            for(int j=1; j<=4; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public void printTable2() {
        for (int i=1; i<=3; i++) {
            for(int j=4; j>=1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public void print99() {
        for (int i=1; i<10; i++) {
            for (int j=1; j<10; j++) {
                System.out.println(i+"*"+j+"="+(i*j));
            }
        }
    }
    /**
     * 삼각형 모양으로 별 출력하기
     * *
     * **
     * ***
     */
    public void printStar() {
        Scanner sc=new Scanner(System.in);
        System.out.println("출력하고 싶은 *삼각형의 층수 입력:");
        int s= sc.nextInt();
        for (int i=1; i<=s; i++) {
            for (int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
