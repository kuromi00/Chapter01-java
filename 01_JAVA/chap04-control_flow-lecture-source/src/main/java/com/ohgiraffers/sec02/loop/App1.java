package com.ohgiraffers.sec02.loop;

import java.util.Scanner;

public class App1 {
    public static void main(String[] args) {
        A_for A=new A_for();
//        A.For();
//        A.ForExample1();
//        A.ForExample2();
//        A.ForExample3();
//        A.ForExample4();
//        A.ForExample5();

        B_ForinFor B=new B_ForinFor();
//        B.printTable();
//        B.printTable2();
//        B.print99();
//        B.printStar();

        C_while C=new C_while();
//        C.While();
//        C.WhileExample();
//        C.doWhileExample2();

        Scanner sc=new Scanner(System.in);
        int s=0;
        do {
            System.out.println("while 선택 예시 메뉴");
            System.out.println("1.testSimpleWhileStatement()");
            System.out.println("2.testWhileExample()");
            System.out.println("3.testDoWhileExample1()");
            System.out.println("0.exit()");
            System.out.print("메뉴 번호 입력 >> ");
            s = sc.nextInt();
            switch (s) {
                case 1:
                    C.While();
                    break;
                case 2:
                    C.WhileExample();
                    break;
                case 3:
                    C.doWhileExample2();
                    break;
                case 0:
                    System.out.println("프로그램 종료");
                    break;
                default:
                    System.out.println("메뉴에 없는 번호입니다");

            }
        }while (s!=0);
    }
}
