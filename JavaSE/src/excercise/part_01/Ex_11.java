package excercise.part_01;

import java.util.Scanner;

public class Ex_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("년도를 입력하세요: ");
        int years = sc.nextInt();
        System.out.print("월을 입력하세요: ");
        int month = sc.nextInt();

        int max_day = switch (month) {
            case 1, 3, 5, 7, 8, 10,12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> {
                if(years % 4 == 0 && years / 100 != 0 || (years % 400 == 0))
                    yield 29;
                else
                    yield 28;
            } // case 2
            default -> {
                System.out.println("없는 달입니다.");
                yield -1;
            }
        }; //switch
        System.out.printf("%년 %월은 %일까지 있습니다.", years, month, max_day);
    } // main
}

