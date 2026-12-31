package excercise.part_03;

public class Ex_24_03 {
    public static void main(String[] args) {

        int a[] = {10, 50, 44, 56, 29, 30, 9, 48, 84, 92};
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            System.out.print(i < a.length - 1 ? ", " : "");
        } // for
        System.out.println("]");

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        System.out.print("합계: " + sum);

        double avg = 0;
        avg = (double)sum / a.length;
        System.out.println("");
        System.out.printf("평균: %.2f",avg);
        System.out.println();

        int max = 0;
        for (int i = 0; i < a.length; i++) {
            if (max < a[i]) {
                max = a[i];
            }
        }
        System.out.print("가장 큰 수: " + max);

        int mini = a[0];
        for (int i = 0; i < a.length; i++) {
            if (mini > a[i]) {
                mini = a[i];
            }
        }
        System.out.println();
        System.out.print("가장 작은 수: " + mini);


    } // main
} //class