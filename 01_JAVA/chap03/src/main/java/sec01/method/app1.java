package sec01.method;

public class app1 {
    //별도메서드 선언
    //메서드선언=접근제어자 반환형 메서드명(매개변수){}
    //메서드정의={}내에 원하는 동작을 코드로 작성
    public void method1() {
        System.out.println("method1호출");
        System.out.println("method1종료");
    }
    public void method2() {
        System.out.println("method2호출");
        System.out.println("method2종료");
    }
    public void method3() {
        System.out.println("method3호출");
        System.out.println("method3종료");
    }

    public static void main(String[] args) {
        System.out.println("메인메서드 호출");
        //코드 추가예정
        //별도로 추가한 메서드 호출
        app1 app1=new app1();
        //push
        app1.method1();
        //pop
        app1.method2();
        app1.method3();

        app1.method1(); //메서드 재사용

        System.out.println("메인메서드 종료");
    }   //메인메서드 끝
}
