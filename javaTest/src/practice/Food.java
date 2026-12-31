package practice;

public class Food {
    public static void main(String[] args) {
        int food = 10;
        while (food > 0) {
            food = food -4;
            System.out.println("남은 사료: " + food);
        }

        int n = 0;
        while (true) {
            n++;
            if (n == 3) {
                break;
            }
        }
        System.out.println("n = " + n);
    }
}
