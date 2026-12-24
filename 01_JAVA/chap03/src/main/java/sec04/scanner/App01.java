package sec04.scanner;
import java.util.Scanner;

public class App01 {
    public static void main(String[] args) {
        /**
         * 1.scanner객체생성
         * 2. JVM내에 키보드 입력을 인식하는 입력장치 생성
         *
         */
        Scanner sc = new Scanner(System.in);

        //자료형별 값 입력받기
        //단어 입력받기
        System.out.print("이름 입력 : ");
        String name=sc.next();  //다음 입력된 첫 번째 토큰을 읽어와 문자열로 반환
        sc.nextLine();  //입력 문제 해결(나중에 설명)
        //2-2. 문장 입력받기
        System.out.print("주소 입력 : ");
        String address= sc.nextLine();  //엔터가 입력되기 전까지의 모든 토큰을 읽어와 문자열로 반환
        /*
        정수가 아닌 다른 자료형 또는 int범위를 초과하는 정수 입력 시
        인풋미스매치가 발생한다
         */
        System.out.print("나이 입력 : ");
        int age=sc.nextInt();   //다음 입력된 첫번째 토큰을 읽어와 변환해서 반환

        System.out.println("키 입력 : ");
        double height=sc.nextDouble();

        System.out.println("name = "+name);
        System.out.println("address = " + address);
        System.out.println("age = " + age);
        System.out.println("height = " + height);

        System.out.print("true/false중 하나 입력: ");
        boolean isTrue=sc.nextBoolean();
        System.out.println("isTrue = " + isTrue);
    }
}