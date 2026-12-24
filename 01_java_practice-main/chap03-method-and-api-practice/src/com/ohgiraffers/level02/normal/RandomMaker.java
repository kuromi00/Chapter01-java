package com.ohgiraffers.level02.normal;

import java.util.Random;
import java.util.Scanner;

public class RandomMaker {
    public void generate() {
        Random random=new Random();
        int random4= random.nextInt(100)+1;
        System.out.println("1~100 난수 : "+random4);
    }
    public void generateInRange(int min, int max) {
        Random random=new Random();
        int rand= random.nextInt(min,max)+1;
        System.out.println("50~60 난수 : "+rand);
    }
}
