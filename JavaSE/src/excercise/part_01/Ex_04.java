package excercise.part_01;

import java.util.Scanner;

public class Ex_04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("과목1: ");
        int subject1 = sc.nextInt();

        System.out.print("과목2: ");
        int subject2 = sc.nextInt();

        System.out.print("과목3: ");
        int subject3 = sc.nextInt();

        double avg = (subject1 + subject2 + subject3) / 3.0;

        String result = (avg >= 60) && subject1 >= 40 && subject2 >= 40 && subject3 >=40 ? "합격" : "불합격";
        System.out.println("평균: %.1f%n, avg");
        System.out.println(result);
 }
    }