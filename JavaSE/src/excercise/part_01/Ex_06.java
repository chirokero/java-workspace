package excercise.part_01;

import java.util.Scanner;

public class Ex_06 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("시간을 초 단위로 입력하세요: ");
        int time = sc.nextInt();
        int hour = time / 3600;
        int seconds = time % 3600;
        int minute = seconds / 60;
        seconds = seconds % 60;
        System.out.printf("%d초는 %d시간 %분 %초입니다.", time, hour, minute, seconds);









        //System.out.println("시간은 " + + + "입니다.");
    }
}
