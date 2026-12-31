package excercise.part_03;

import java.util.Scanner;

public class Ex_25_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int seats[] = new int[10];

        while (true) {
            System.out.print("좌석을 예약하시겠습니까? ");
            int answer = sc.nextInt();
            if (answer == 0) {
                System.out.println("예약이 종료되었습니다.");
                break;
            }

            System.out.println("현재의 예약 상태는 다음과 같습니다: ");
            System.out.println("------------------------------------");
            System.out.println("1, 2, 3, 4, 5, 6, 7, 8, 9, 10 ");
            for (int a : seats)
                System.out.print(a + ", ");
            System.out.println("");
        }

        for (int i = 0; i < seats.length; i++) {
            System.out.println(seats[i]);
            if (i < seats.length - 1) {
                System.out.print(", ");
                System.out.println();
                System.out.println("------------------------------------");
                System.out.println("몇번째 좌석을 예약하시겠습니까?: ");

                int isCountinue = sc.nextInt();

            }

        }

    }
}




