package sec01.method;

public class app2 {
    public void methodA() {
        System.out.println("methodA호출");
        methodB();
        System.out.println("methodA종료");
    }
    public void methodB() {
        System.out.println("methodB호출");
        methodC();
        System.out.println("methodB종료");
    }
    public void methodC() {
        System.out.println("methodC호출");
        System.out.println("methodC종료");
    }

    public static void main(String[] args) {
        System.out.println("메인메서드 호출");
        //코드 추가예정
        //별도로 추가한 메서드 호출
        app2 app2=new app2();
        //push
        app2.methodA();
        //pop

        System.out.println("메인메서드 종료");
    }   //메인메서드 끝
}
