package chapter05.classPart;

public class FunctionTest {
    public static void main(String[] args) {
        //매서드 밖에 선언되는 것 "", 매서드 안에 선언되는 것은 로컬변수

        int num1 = 10; // 로컬변수
        int num2 = 20;

        int sum = add(num1, num2);
        System.out.printf("%d + %d = %d 입니다",num1, num2, sum);

    }// main

    public static int add(int n1, int n2){
        int result = n1 + n2;
        return result;
    }
}
