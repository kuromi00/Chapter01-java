package sec01.method;

public class app4 {
    //리턴 타입-반환형
    //void-리턴할 값이 없음
    //기본 자료형-메서드가 종료되고 호출한 곳으로 돌아갈 때 기본 자료형 값을 들고 돌아감
    //String-메서드가 종료되고 호출한 곳으로 돌아갈때 string을 들고 돌아감
    public int testmethod() {
        //return-들고 돌아갈 값
        return 1234;
    }

    /**
     * 전달받은 두 실수를 더해서 반환하는 메서드
     * @param num1
     * @param num2
     * @return num1+num2
     */
    public double twoNumberSum(double num1,double num2) {
        return num1+num2;
    }

    public static void main(String[] args) {

        app4 app4 = new app4();

        int res=app4.testmethod();
        System.out.println("res = " + res);
        System.out.println(app4.twoNumberSum(10.1,3.3));

    }
}
