package practice;

public class Stay {
    public static void main(String[] args) {

        int[] nights = {2, 5, 3};
        int sum = 0;

        for (int i = 0; i < nights.length; i++) {
            sum = sum + nights[i]
            System.out.println("합: " + sum);
        }
    }
}
