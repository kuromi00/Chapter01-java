package com.ohgiraffers.sec03.branch;

public class A_break {
    public void Break() {
        int sum=0;  //합계 누적용 변수 선언
        int i=1;
        while(true) {
            sum+=i;
            if(i==100) {
                break;
            }
            i++;
        }
        System.out.println("sum="+sum);
    }
    public void print99() {
        for (int i=1; i<10; i++) {
            if (i<6) break;
            for (int j=1; j<10; j++) {
                System.out.println(i+"*"+j+"="+(i*j));
            }
        }
        /**
         * 중첩 반복문 내에서 break문 사용시 이름을 지정하면
         * 같은 이름의 for문까지 jump하여 멈추게 할 수 있다.
         */

    }
    public void testJumpBreak() {
        label://for(;;)에 대한 이름 지정
        for(;;) {   //무한루프
            for (int i=0; i<10; i++) {
                System.out.println(i);
                if(i==5) break label;
            }
        }
    }

}
