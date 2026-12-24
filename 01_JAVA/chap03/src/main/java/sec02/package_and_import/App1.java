package sec02.package_and_import;

public class App1 {
    public static void main(String[] args) {
        //실제 클래스 명은 패키지명+클래스명
        //다른 패키지에 존재하는 클래스를 가져와서 사용하려면
        //어디에 위치한 클래스인지 패키지명과 클래스명을 모두 명시
        sec01.method.Calc calc=new sec01.method.Calc();
        System.out.println("calc.add(5,10) = " + calc.add(5,10));
        System.out.println("calc.minus(10,5) = " + calc.minus(10,5));
    }
}
