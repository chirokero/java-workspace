package practice;

public class Loop {
    public static void main(String[] args) {


                for (int i = 1; i <= 3; i++) {
            System.out.println(i + "번 방 청소");
        }
        int sum = 0;
        for (int day = 1; day <=4 ; day++) {
            sum = sum + day;
        }
        System.out.println("합: " + sum);
    }
}
