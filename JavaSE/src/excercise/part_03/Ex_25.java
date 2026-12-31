package excercise.part_03;

import java.util.Scanner;

public class Ex_25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int seats[] = new int[10]; // while 안에 들어가 있으면 계속 초기화 되기 때문에 // 좌석의 예약 상태를 저장할 배열

        while (true) {//좌석 정보를 저장하는 변수
            System.out.print("좌석을 예약하시겠습니까? (1 또는 0): ");

            int isContinue = sc.nextInt();
            if (isContinue == 0) break; // if문이 한 문장일 경우 대괄호 없어도 됨

            System.out.println("현재의 예약 상태는 다음과 같습니다.");
            System.out.println("===================================");
            System.out.println(" 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 ");
            System.out.println("===================================");
            // 좌석의 예약 상태 출력
            for (int i : seats) {
                System.out.printf("%2d", i); //%2d = 자릿수 의미 (스페이스)
            }//for
            System.out.println(); // 줄바꿈


                    while (true) {
                        System.out.print("몇 번째 좌석을 예약하시겠습니까? ");
                        int seatNo = sc.nextInt();

                        if (seats[seatNo - 1] == 1) {
                            System.out.printf("%d번 자리는 예약할 수 없습니다.%n", seatNo);
                        } else  {
                            seats[seatNo - 1] = 1;
                            System.out.println("예약되었습니다.");
                            break;
                        } //else
            }//while
        }//main
    }
}
