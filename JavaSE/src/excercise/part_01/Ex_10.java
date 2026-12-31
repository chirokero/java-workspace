package excercise.part_01;

import java.util.Scanner;

public class Ex_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("년도를 입력하세요: ");
        int year = sc.nextInt();

// 4의 배수이면서 100의 배수가 아닌 해는 윤년이다. 400의 배수인 해는 윤년이다. 그 외에는 평년이다
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("윤년 입니다.");
        } else {
            System.out.println("평년 입니다.");

        }
    }
}
