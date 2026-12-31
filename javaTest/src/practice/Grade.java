package practice;

public class Grade {
    public static void main(String[] args) {
        int nights = 7;

        if (nights >= 10) {
            System.out.println("20% 할인");
        } else if (nights >= 5) {
            System.out.println("10% 할인");
        } else {
            System.out.println("할인 없음");
        }
    }
}
