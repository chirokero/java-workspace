package excercise.part_03;

public class Ex_24 {
    public static void main(String[] args) {

        int a[] = {10, 50, 44, 56, 29, 30, 9, 48, 84, 92};
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            System.out.print(i < a.length - 1 ? "," : ""); // i 가 배열의 끝 번호가 아니면 , 를 출력해라
        }
        System.out.print("]");
        System.out.println();


        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
        }
        System.out.println("합계: " + sum);


        double avg = (double) sum / a.length;
        System.out.println("평균: " + avg); // "평균: %.2f,avg

        System.out.println();
        int max = 0;
        for (int i = 0; i < a.length; i++) {
            if (max < a[i]) {
                max = a[i];
            }
        }
        int min = max;
        for (int i = 0; i < a.length; i++) {
            if (min > a[i]) {
                min = a[i];
            }
        }
        System.out.printf("최대값 = %d%n최소값 = % d",max,min);
    }
}