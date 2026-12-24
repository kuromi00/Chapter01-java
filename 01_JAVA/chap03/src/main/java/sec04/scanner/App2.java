package sec04.scanner;

import java.util.Scanner;

public class App2 {
    /**
     * scanner사용시 주의사항
     * 1. 개행 문자를 남기는 메서드(next(),nextInt(),nextDouble(), ...)
     * nextLine()이 오면 입력을 넘어가는 문제
     *
     */
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("점수입력");
        int num= sc.nextInt();
        sc.nextLine();
        System.out.print("이름");
        String str= sc.nextLine();

        System.out.println(num);
        System.out.println(str);

        
        System.out.print("단어입력");
        String word =sc.nextLine();
        System.out.println("word = " + word);

        System.out.print("점수입력1");
        int num1= sc.nextInt();
        System.out.print("점수입력2");
        int num2= sc.nextInt();
        sc.nextLine();  //입력 버퍼에 개행 문자 제거용도로 사용됨
        System.out.print("문자 입력");
        char ch=sc.nextLine().charAt(0);

        System.out.println("ch = " + ch);
    }
    /**
     * nextline을 제외한 next메서드는
     * 공백문자를 토큰을 구분하는 기준으로 삼기 때문에
     * 입력되는 값에 공백문자가 포함되면 버퍼에 값이 남아있기 때문에
     * 오류가 발생할 수 있다.
     *
     */

}
