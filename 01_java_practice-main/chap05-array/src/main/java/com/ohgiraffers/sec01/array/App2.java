package com.ohgiraffers.sec01.array;

public class App2 {
    public static void main(String[] args) {

        //배열 선언 및 할당
        int[] arr=new int[4];   //[0][1][2][3]

        //JVM 메모리 영역 중 힙은 비어있는 상태로 존재할 수 없다
        //할당 시 각 자료형의 기본값으로 초기화되어있음
        //자료형 별 기본값
        //정수랑 실수=0,0L,0.0f,0.0
        //char->'\u0000'(유니코드0번)
        //boolean->false
        //참조형(String)->null

        //향상된 for이용
        for (int num:arr) {
            System.out.println("num="+num);
        }

        //참조형 변수에 저장된 주소 확인하기
        //[참조형 변수(Reference Variable)]
        //new 연산자에 의해서 할당된 공간의 주소를 저장하기 위한 변수
        //참조형 변수는 주소를 저장하고 있다는 것을 꼭 기억

        int[] iarr=new int[5];
        double[] darr=new double[10];

        //출력 결과:[자료형@0x해시코드]
        System.out.println("iarr = " + iarr);
        System.out.println("darr = " + darr);

        /**
         * hashCode():객체(배열)의 주소값을 10진수로 변환하여
         * 생성한 객체(배열)의 고유한 정수값을 반환하는 메서드
         */
        System.out.println("iarr.hashCode():"+iarr.hashCode());
        System.out.println("darr.hashCode():"+darr.hashCode());

        //배열명,length:배열의 길이(칸 수)를 반환
        System.out.println("iarr.length:"+iarr.length);
        System.out.println("darr.length:"+darr.length);

        //한 번 생성된 배열은 길이를 변경할 수 없다
        //새로운 배열을 생성하여 기존 참조형 변수에 새 배열의 주소를 대입
        //==새 배열 참조
        iarr=new int[100];
        System.out.println("수정된 iarr.hashCode():"+iarr.hashCode());
        System.out.println("수정된 iarr.length():"+iarr.length);

        //자바의 null:저장된 주소가 없다(참조하는 객체가 없다)
        //DB의 null:빈칸(저장된 데이터가 없다)

        iarr=new int[50];
        System.out.println("수정된 iarr.hashCode():"+iarr.hashCode());
        System.out.println("수정된 iarr.length():"+iarr.length);

        iarr=null;  //iarr에 아무 배열도 참조하지 앟는다는 null대입

//      java.lang.NullPointerException : 아무것도 참조하지 못할때 발생하는 에러
        System.out.println("수정된 iarr.hashCode():"+iarr.hashCode());
        System.out.println("수정된 iarr.length():"+iarr.length);

    }
}
