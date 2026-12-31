package excercise.part_01;

import java.util.Scanner;

public class Ex_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("연산자 (+,-,*,/) :");
        String op = sc.nextLine();
        System.out.print("첫번째 정수: ");
        int num1 = sc.nextInt();
        System.out.print("두번째 정수: ");
        int num2 = sc.nextInt();

        int result = switch (op) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> {
                if (num2 == 0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    yield -999; //값이 반환되지 않으면 계속해서 진행되기 때문에 의미없는 숫자를 돌려줌
                }

                yield num1 / num2;
            }
            default -> {
                System.out.println("연산자를 잘못 입력했습니다.");
                yield -999;
            }//default
        }; //switch

        System.out.printf("%d,%s,%d = %d",num1,op,num2,result);
    }
}

