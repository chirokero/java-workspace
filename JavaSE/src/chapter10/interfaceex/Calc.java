package chapter10.interfaceex;

public interface Calc {
    double PI = 3.14; // 인터페이스에 선언된 변수는 묵시적으로 상수가 된다. final / 인터페이스는 객체 생성 불가
    // 변수 안에 자동으로 public static final 이 붙는다.
    int ERROR = -999999; // 상수기 때문에 대문자로 입력


    int add(int num1, int num2);
    int substract(int num1, int num2);
    int times(int num1, int num2);
    int divide(int num1, int num2);





}
