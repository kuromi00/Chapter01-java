package sec02.package_and_import;

import sec01.method.Calc;
import java.lang.*; //패키지 내 모든 클래스 가져오기

public class App2 {
    /**
     * 다른 클래스를 가져와서 사용하기 위해
     *
     */
//    sec01.method.Calc calc=new sec01.method.Calc();
//        System.out.println("calc.add(5,10) = " + calc.add(5,10));
    //임포트된 메소드는 페키지명을 생략하고 사용할 수 있음


    public static void main(String[] args) {
        Calc calc=new Calc();
        System.out.println(calc.add(10,40));
        System.out.println(calc.minus(40,10));
    }

}
