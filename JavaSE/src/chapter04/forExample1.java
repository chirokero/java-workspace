package chapter04;

public class forExample1 {
    public static void main(String[] args) {

        int sum = 0; // 합계 저장의 변수
        for (int i = 1; i <= 10; i++) {
        sum += i;

        }
        System.out.printf("1부터 10까지의 합은 %d 입니다.", sum);
    }
}
