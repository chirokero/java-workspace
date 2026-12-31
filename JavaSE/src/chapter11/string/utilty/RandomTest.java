package chapter11.string.utilty;

import java.util.Random;

public class RandomTest {
    public static void main(String[] args) {
        Random r = new Random(10);
        System.out.println("int = " +r.nextInt());
        System.out.println("double = "+r.nextDouble());

        System.out.println("1~10 사이 정수 난수: " + (r.nextInt(10)+1));

    }
}
