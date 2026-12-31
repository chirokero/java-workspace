package excercise.part_01;

import java.util.Scanner;

public class Ex_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("이름: ");
        String name = sc.next();
        System.out.print("나이: ");
        int age = sc.nextInt();
        System.out.print("키: ");
        double height = sc.nextDouble();

        System.out.printf("이름은 %s이고 나이는 %d살, 키는 %.2fcm 입니다.", name, age, height);
    }
}
