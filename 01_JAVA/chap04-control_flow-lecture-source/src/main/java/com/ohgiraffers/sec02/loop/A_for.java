package com.ohgiraffers.sec02.loop;

import java.util.Random;
import java.util.Scanner;

public class A_for {
    /**
     * for (초기식; 조건식; 1씩 증감;) {
     *     조건식이 true일때 반복 수행할 구문
     * }
     *
     * 실행 순서:
     * 1회전:1->2->3->4
     * 2회전 이후:2->3->4
     *
     * 조건식이 false가 되는 순간 반복종료
     */
    //단순 for문
    public void For() {
        for (int i=1; i<10; i++) {
            System.out.println("출력:"+i);
        }

        /**
         * 로또번호6개 생성(중복제거X,정렬X)
         */
    }

    public void ForExample1() {
        Random rand=new Random();
        for (int i=1; i<=6; i++) {
            System.out.println("난수:"+(rand.nextInt(45)+1));
        }
    }

    public void ForExample2() {
        int j=0;
        for (int i=1; i<=100; i++) {
            j+=i;
        }
        System.out.println("1부터 100까지의 합:"+j);
    }

    public void ForExample3() {
        int j=0;
        Scanner sc=new Scanner(System.in);
        System.out.print("1보다 큰 정수 입력:"
        );
        int s=sc.nextInt();
        for (int i=1; i<=s; i++) {
            j+=i;
        }
        System.out.println("1부터 입력된 숫자까지의 합:"+j);
    }

    /**
     * 사용자로부터 2개의 값을 입력받아
     * 둘중 작은값이상 큰값이하까지의 합 구하기
     */
    public void ForExample4() {
        Scanner sc=new Scanner(System.in);
        int j=0;
        System.out.print("첫번째 정수 입력");
        int s1=sc.nextInt();
        System.out.print("두번째 정수 입력");
        int s2=sc.nextInt();
        int min=0;
        int max=0;
        if (s1>s2) {
            max=s1;
            min=s2;
        } else {
            max=s2;
            min=s1;
        }
        for (int i=min; i<=max; i++) {
            j+=i;
        }
        System.out.println("작은값이상 큰값이하까지의 합:"+j);
    }

    public void ForExample5() {
        Scanner sc=new Scanner(System.in);
        int j=0;
        System.out.print("첫번째 정수 입력");
        int s1=sc.nextInt();
        System.out.print("두번째 정수 입력");
        int s2=sc.nextInt();

        int min=Math.min(s1,s2);
        int max=Math.max(s1,s2);

        for (int i=min; i<=max; i++) {
            j+=i;
        }
        System.out.println("작은값이상 큰값이하까지의 합:"+j);
    }
}
