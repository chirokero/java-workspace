package excercise.part_01;

import java.util.Scanner;

public class Ex_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("태어난 해를 입력하세요: ");
        int year = sc.nextInt();

        String animal;

        switch  (year % 12) {
            case 0:
                animal = "원숭이";
                break;
            case 1:
                animal = "닭";
                break;
            case 2:
                animal = "개";
                break;
            case 3:
                animal = "돼지";
                break;
            case 4:
                animal = "쥐";
                break;
            case 5:
                animal = "소";
                break;
            case 6:
                animal = "호랑이";
                break;
            case 7:
                animal = "토끼";
                break;
            case 8:
                animal = "용";
                break;
            case 9:
                animal = "뱀";
                break;
            case 10:
                animal = "말";
                break;
            default:
                animal = "양";
                break;

        }

        System.out.printf("%d년생은 %s띠 입니다.", year, animal);

    }
}
