package excercise.part_03;

public class Ex_24_02 {
    public static void main(String[] args) {

        int [] a = {10, 50, 44, 56, 29, 30, 9, 48, 84, 92};
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            System.out.print(i < a.length-1 ? ", " : "");
        }
        System.out.print("]");

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
            System.out.println();
            System.out.println("합계: " + sum);
            double avg = (double) sum / a.length;
            System.out.printf("평균: %.2f",avg);
    } //main
} //class
