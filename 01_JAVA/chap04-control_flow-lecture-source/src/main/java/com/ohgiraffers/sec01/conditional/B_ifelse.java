package com.ohgiraffers.sec01.conditional;

import java.util.Scanner;

public class B_ifelse {
    public void tNIS2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수 하나 입력:");
        int input = sc.nextInt();

        if(input>=0) {
            if (input % 2 == 0) {
                System.out.println("짝수");
            } else {
                System.out.println("홀수");
            }
        }
    }

}
