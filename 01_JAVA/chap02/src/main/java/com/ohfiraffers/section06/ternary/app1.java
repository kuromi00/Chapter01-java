package com.ohfiraffers.section06.ternary;

public class app1 {
    public static void main(String[] args) {
        int num1=10;
        int num2=-10;

        //양수인지 음수인지 판별
        int res1=(num1>0)? 1:0;
        int res2=(num2>0)? 1:0;

        System.out.println(res1==1?"양수다":"음수다");
        System.out.println(res2==1?"양수다":"음수다");

        System.out.println("=======삼항 연산자 중첩 사용=======");

        int num=-10;
        String res=(num==0)?"0입니다":(num>0?"양수입니다":"음수입니다");
        System.out.println(res);
    }


}
