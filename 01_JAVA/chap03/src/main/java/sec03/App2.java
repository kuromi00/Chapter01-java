package sec03;
import java.lang.*;
import java.util.Random;
import java.util.Scanner;

public class App2 {
    public static void main(String[] args) {
        double rand=Math.random();
        //math의 모든 필드,메서드는 static
        System.out.println("Math.rand = " +((int)(rand*13)));
        System.out.println("Math.rand = " +((int)(rand*256)));
        System.out.println("Math.rand = " +((int)(rand*10+1)));
        System.out.println("Math.rand = " +((int)(rand*45+1)));
        
        Random random=new Random();
        int random4= random.nextInt(12);
        System.out.println("random4 = " + random4);

        int random5=random.nextInt(45)+1;
        System.out.println("random5 = " + random5);

        Scanner scan=new Scanner(System.in);


    }
}
