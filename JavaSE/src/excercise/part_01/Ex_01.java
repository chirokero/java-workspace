package excercise.part_01;

import java.util.Scanner;

public class Ex_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 입력하세요: ");
        int num = sc.nextInt();

        boolean result = (num > 0);

        System.out.println("num의 값: "+ num);
//        System.out.printf("result의 값: %b, result");
        System.out.println("result의 값: " + result);

    }
}
