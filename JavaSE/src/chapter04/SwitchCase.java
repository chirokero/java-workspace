package chapter04;

import java.util.Scanner; // 다른 패키지에서 기능을 가져옴

public class SwitchCase {
    public static void main(String[] args) {
// 순서 물어보기
        Scanner sc = new Scanner (System.in);
        System.out.print("등수를 입력하세요: ");
        int ranking = sc.nextInt(); // sc가 가지고 있는 기능, 사용자에게 입력받는 값
        char medalColor;

        switch (ranking) { //정수, 문자, 문자열만 가능 / 실수 X
            case 1 : medalColor = 'G';
                break;
            case 2 : medalColor = 'S';
                break;
            case 3 : medalColor = 'B';
                break;
            default : medalColor = 'A';
        } // switch


        System.out.printf("%d등 메달의 색깔은 %c 입니다.", ranking, medalColor);  // printf() : formatted print
        System.out.println();
       // System.out.println(ranking + "등 메달의 색깔은 " + medalColor + " 입니다.");
    } //main
} // class
