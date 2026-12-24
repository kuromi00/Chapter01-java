package com.ohgiraffers.section02.variable;

public class App1 {
    public static void main(String[] args) {
        int age=26;
        int True=20;
        int _age=26;
        int $harp=16;

        byte bnum;  //1B
        short snum; //2B
        int inum;   //4B
        long lnum;  //8B
        float fnum; //4B
        double dnum;//8B
        char ch;    //2B
        boolean isTrue;//1B
        String str; //4B

        bnum=1;
        snum=2;
        inum=4;
        lnum=8L;
        fnum=4.0f;
        dnum=8.0;
        ch='a';
        isTrue=true;
        str="Hello World";

        System.out.println("bnum="+bnum);
        System.out.println("snum="+snum);
        System.out.println("inum="+inum);
        System.out.println("lnum="+lnum);
        System.out.println("fnum="+fnum);
        System.out.println("dnum="+dnum);
        System.out.println("ch="+ch);
        System.out.println("isTrue="+isTrue);
        System.out.println("str="+str);
    }
}
