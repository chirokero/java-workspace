package excercise.part_01;

public class Ex_05 {
    public static void main(String[] args) {

        int x = 100;
        int y = 200;

        System.out.println("교환 전 : x = " + x + " 교환 전 : y = " + y);
        //System.out.printf("교환 전: x= %d, y=%d", x, y);

        int temp = x;
        x = y;
        y = temp;
        System.out.println("교환 후 : x = " + x + " 교환 후 : y = " + y);
    }
}
