package excercise.part_01;

import java.util.Scanner;

public class sdf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("태어난 해를 입력하세요: ");
        int year = sc.nextInt();


        String animal = switch (year % 12) {
            case 0 -> "원숭이";
            case 1 -> "닭";
            case 2 -> "개";
            case 3 -> "돼지";
            case 4 -> "쥐";
            case 5 -> "소";
            case 6 -> "호랑이";
            case 7 -> "토끼";
            case 8 -> "용";
            case 9 -> "뱀";
            case 10 -> "말";
            case 11 -> "양";
            default -> "error";
        }; //switch 끝에 세미콜론 필수
        System.out.printf("%d년생은 %s띠 입니다.",year,animal);
    } //main
} //class