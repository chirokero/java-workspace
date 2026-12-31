package excercise.part_01;

import java.util.Scanner;

public class Ex_15_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("연산자 (+,-,*,/) :");
        String op = sc.nextLine();
        System.out.print("첫번째 정수: ");
        int num1 = sc.nextInt();
        System.out.print("두번째 정수: ");
        int num2 = sc.nextInt();

        boolean isError = false;
        int result = 0;

        switch (op) {
            case "+" -> result = num1 + num2;
            case "-" -> result = num1 - num2;
            case "*" -> result = num1 * num2;
            case "/" -> {
                if (num2 == 0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    isError = true;
                } else {
                    result = num1 / num2;
                }
            } //case
            default -> {
                System.out.println("연산자를 잘못 입력했습니다.");
            isError = true;
            }//default
        }
        ; //switch

        System.out.printf("%d,%s,%d = %d", num1, op, num2, result);
    }
}
