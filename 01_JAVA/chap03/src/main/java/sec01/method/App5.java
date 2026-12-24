package sec01.method;

public class App5 {

    public static void main(String[] args) {
        /**
         * static 키워드
         * -정적,고정
         * -JVM의 static 영역이 존재
         * -static 키워드가 붙은 변수/메서드는 JVM의 static 영역에 할당됨
         */

        //논스태틱 메서드 호출
        App5 app5=new App5();
        System.out.println(app5.plus(1,2));

        //스태틱 메서드 호출
        System.out.println(minus(5,3));
        System.out.println(app5.minus(5,3));
    }
    //스태틱 메서드가 아님
    public String plus(int num1,int num2){
        return "합계: "+(num1+num2);
    }
    //스태틱 메서드
    public static String minus(int num1,int num2) {
        return "차: "+(num1-num2);
    }
}
