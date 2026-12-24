package com.ohgiraffers.sec01.conditional;

import java.util.Scanner;

public class D_스위치문 {
    //    switch(비교할변수) {
//
//        case 비교값1 :
//            비교값1과 일치하는 경우 실행할 구문;
//            break;
//        case 비교값2 :
//            비교값2와 일치하는 경우 실행할 구문;
//            break;
//        default :
//            case에 모두 해당하지 않는 경우 실행할 구문;
//            break;
//    }
    //정수 또는 문자 또는 문자열 결과가 반환되는 결과 가능
    //break
    public void testSimpleSwitchStatement() {
        Scanner sc = new Scanner(System.in);
        //정수2개 입력받음
        //int two=sc.nextInt();

        System.out.println("첫 번째 정수 : ");
        int first = sc.nextInt();

        System.out.println("두 번째 정수 : ");
        int second = sc.nextInt();
        sc.nextLine();

        System.out.println("연산 기호 입력: ");
        char op = sc.nextLine().charAt(0);

        int result = 0;

        switch (op) {
            case 'X':
            case 'x':
                System.out.println("x 선택"); //break가 없다면 다음 케이스로 이동한다
            case '+':
                result = first + second;
                break;
            case '-':
                result = first - second;
                break;
            case '*':
                result = first * second;
                break;
            case '/':
                result = first / second;
                break;
            case '%':
                result = first % second;
                break;
            default:
                System.out.println("잘못된 연산자입니다");
                return;
        }
        System.out.println(first + op + second + result);
        System.out.printf("%d %c %d = %d\n", first, op, second, result);
//        %d==decimal
//        %c==charactor
//        %\n==개행문자
    }
    public void testSimpleSwitchStatement2() {
        Scanner sc = new Scanner(System.in);
        //정수2개 입력받음
        //int two=sc.nextInt();

        System.out.println("첫 번째 정수 : ");
        int first = sc.nextInt();

        System.out.println("두 번째 정수 : ");
        int second = sc.nextInt();
        sc.nextLine();

        System.out.println("연산 기호 입력: ");
        char op = sc.nextLine().charAt(0);

        int result = switch (op) {
            case '+' -> first + second;
            case '-' -> first - second;
            case '*' -> first * second;
            case '/' -> first / second;
            case '%' -> first % second;
            default -> {
                System.out.println("잘못된 연산자입니다");
                yield 0;
            }
        };
        System.out.println(first + op + second + result);
        System.out.printf("%d %c %d = %d\n", first, op, second, result);
//        %d==decimal
//        %c==charactor
//        %\n==개행문자
    }
}
