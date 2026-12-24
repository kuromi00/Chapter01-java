package sec03;
import java.lang.*;

public class App1 {
    /*
    API
     */
    public static void main(String[] args) {
        //math의 모든 필드,메서드는 static
        double pi=Math.PI;
        System.out.println("pi = " + pi);
        System.out.println("abs = " +Math.abs(-30));
        System.out.println("Math.max = " + Math.max(12,23));
        System.out.println("Math.min = " +Math.min(22,333));
        System.out.println("Math.rand = " +((int)(Math.random()*100)));
    }
}
