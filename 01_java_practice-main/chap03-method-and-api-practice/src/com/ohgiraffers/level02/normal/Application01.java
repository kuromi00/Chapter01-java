package com.ohgiraffers.level02.normal;

public class Application01 {
    public static void main(String[] args) {
        RandomMaker R=new RandomMaker();
        R.generate();
        R.generateInRange(50,60);
    }
}
