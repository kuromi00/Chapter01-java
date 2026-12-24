package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class level3 {
    public void Q1() {
        Scanner sc=new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int first=sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int second=sc.nextInt();
        sc.nextLine();

        System.out.print("연산 기호(+,-,*,/) : ");
        char op=sc.nextLine().charAt(0);

        int result = 0;
        switch (op) {
            case '+' : result=first + second; break;
            case '-' : result=first - second; break;
            case '*' : result=first * second; break;
            case '/' : if (second==0) { System.out.println("0으로 나눌 수 없습니다"); return; }
            else { result=first / second; break; }
            default : {
                System.out.println("지원하지 않는 연산입니다");
                return;
            }
        };
        System.out.printf("%d %c %d = %d\n", first, op, second, result);
    }
    public void Q2() {
        Scanner sc= new Scanner(System.in);
        System.out.print("나이를 입력하세요 : ");
        int age= sc.nextInt();
        sc.nextLine();
        System.out.print("이름을 입력하세요 : ");
        String name= sc.nextLine();

        System.out.print("좋아하는 색을 한 단어로 입력하세요 : ");
        String color= sc.next();

        System.out.println("나이 : "+age);
        System.out.println("이름 : "+name);
        System.out.println("좋아하는 색 : " + color);
    }
}
