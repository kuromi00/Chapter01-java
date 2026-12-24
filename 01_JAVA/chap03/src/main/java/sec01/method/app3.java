package sec01.method;

public class app3 {
    /**
     * 전달받은 나이를 출력하는 메서드
     * @param age 나이를 의미하는 정수형 타입 값
     */
    public void printAge(int age) {
        //매개 변수 나이: 전달 받은 정수형 값을 저장하는 변수
        //나이는 현재 메서드(printage)에서만 사용 가능한 지역변수 범위를 가짐
        System.out.println("당신의 나이는 "+age+"00살입니다");
    }

    /**
     * 전달받은 매개변수 값을 이용해 소개 글을 출력하는 메서드
     * @param name
     * @param age
     * @param gender
     */
    public void introduce(String name,int age,char gender) {
        System.out.println("당신의 이름은"+name+"이고, "+
                "나이는 "+age+"세,"+
                "성별은 "+gender+"자 입니다");
        //return;
    }
    public static void main(String[] args) {
        app3 app3=new app3();
        //전달 인자의 타입은 반드시 호출하려는 메서드의 매개변수 타입과 같아야 함
        //전달 인자의 개수는 반드시 호출하려는 메서드의 매개변수 개수와 같아야 함
        //전달 인자의 순서는 반드시 호출하려는 메서드의
        app3.printAge(10);
        app3.printAge(40);
        app3.introduce("현호",17,'남');
    }
    /**
     * 주석 입력 -> /**입력후 엔터
     */
}
