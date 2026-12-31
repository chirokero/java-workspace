package chapter04;

public class GoGoDan {
    public static void main(String[] args) {
        for (int i = 2; i <= 9 ; i++) {
            System.out.println(i+ "단");
            for (int j = 1; j < 9; j++) {
                //System.out.println(i + "x" + j + "=" + i * j);
                System.out.printf("%d X %2d = %02d%n", i, j, i*j);
            } // inner for
            System.out.println();
        } // outer for
    }
}
