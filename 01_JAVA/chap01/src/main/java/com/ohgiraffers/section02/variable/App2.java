package com.ohgiraffers.section02.variable;

class sub {
    static int b=50;
    static String 아이디="링크";
}

public class App2 {
    static int a=23;
    public static void main(String[] args) {
        /*dd*/
        int age;
        int age1;
        int True;
        int UserName;
        double avg=1.23;

        String str="hi";
        // 변수명의 길이 제한은 없다.
        System.out.println(a);
        System.out.println(sub.b);
        System.out.println(str);
        System.out.println(sub.아이디);
        System.out.println(1_000_000+2_000_000);

        //
        int salary = 200_000;
        int bonus=1_000_000;
        System.out.println("보너스를 포함한 급여:"+bonus+salary+"원");
        System.out.println("1번 고객에게 100포인트를 지급했습니다.");
        System.out.println("2번 고객에게 100포인트를 지급했습니다.");
        System.out.println("3번 고객에게 100포인트를 지급했습니다.");
        System.out.println("4번 고객에게 100포인트를 지급했습니다.");
        System.out.println("5번 고객에게 100포인트를 지급했습니다.");
        System.out.println("6번 고객에게 100포인트를 지급했습니다.");
        System.out.println("7번 고객에게 100포인트를 지급했습니다.");

        int point = 200;
        System.out.println("1번 고객에게"+point+"를 지급했습니다.");
        System.out.println("2번 고객에게"+point+"를 지급했습니다.");
        System.out.println("3번 고객에게"+point+"를 지급했습니다.");
        System.out.println("4번 고객에게"+point+"를 지급했습니다.");
        System.out.println("5번 고객에게"+point+"를 지급했습니다.");

        int sum=0;
        System.out.println("sum= "+sum);

        sum=sum+100;
        System.out.println("sum= "+sum);

        sum=sum+200;
        System.out.println("sum= "+sum);
    }
}
