package com.ohfiraffers.section05.logi;

public class app2 {
    public static void main(String[] args) {
//         1. num이 1 초과, 100 이하의 값이 맞는가? /
int num = 150;
System.out.println(num>1&&100>=num);


/// 2. ch가 영어 대문자가 맞는가?/
char ch = 'a';
System.out.println(ch>='A' && 'Z'>=ch);


/// 3. ch2가 대소문자 구분 없이 'y'가 맞는가? /
char ch2 = 'x';
System.out.println(ch2=='Y'||ch2=='y');


/// 4. ch3가 대소문자 구분 없이 영어 알파벳이 맞는가?
        char ch3 = 'A';
        System.out.println("비교값="+((ch3>='a' && ch3<='z')||(ch3>='A'&&ch3<='Z')));
    }
}
