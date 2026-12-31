package practice;

public class Walk {
    public static void main(String[] args) {
        int km = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + "일째 산책");
km = km + 2;
        }
        System.out.println("모두 " + km + "km");
    }
}
