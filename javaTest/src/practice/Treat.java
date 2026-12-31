package practice;

public class Treat {
    public static void main(String[] args) {
        int age = 3;

        if (age < 1) {
            System.out.println("아기 간식");
        } else if (age > 7) {
            System.out.println("노견 간식");
        } else {
            System.out.println("보통 간식");
        }
    }
}
