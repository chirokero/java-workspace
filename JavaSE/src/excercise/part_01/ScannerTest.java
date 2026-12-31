package excercise.part_01;

import java.util.Scanner;

public class ScannerTest {
    public static void main(String[] args) {
        // 키보드 입력을 처리하는 Scanner 클래서 객체 생성
        Scanner sc = new Scanner(System.in);

        System.out.print("이름을 입력하세요: ");
        String name = sc.next(); // 한 단어 입력

        sc.nextLine(); // 버퍼에 남아있는 줄바꿈 제거
        System.out.print("주소를 입력하세요: ");
        String address = sc.nextLine(); // 공백을 포함한 문자열 입력

        System.out.printf("이름: %s%n주소: %s", name, address); //%n = new line (줄바꿈)

    }
}
