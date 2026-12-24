package com.ohgiraffers.sec01.conditional;

import java.util.Scanner;

public class C_ifelseif {
    public void tIEIS() {
        Scanner sc=new Scanner(System.in);
        int score=sc.nextInt();
        
        String grade="";

        //중괄호 생략 시 다음 한줄을 if문 구문으로 취급
        if(score>=90) {
            grade="A";
        } else if(score>=80) {
            grade="B";
        } else if(score>=80) {
            grade="C";
        } else if(score>=80) {
            grade="D";
        } else
            grade="F";
        System.out.println("grade = " + grade);
    }
    public void tIEIS2() {
        Scanner sc=new Scanner(System.in);
        int score=sc.nextInt();

        String grade="";

        if(score>=90) {
            grade="A+";
            if (score>=95) grade +="+";
        } else if(score>=85) {
            grade="B+";
        } else if(score>=80) {
            grade="B";
        } else if(score>=75) {
            grade="C+";
        } else if(score>=70) {
            grade="C";
        } else
            grade="F";
        System.out.println("grade = " + grade);
    }
    public void Switch() {

    }
}
