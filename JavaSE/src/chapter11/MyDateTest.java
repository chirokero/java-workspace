package chapter11;

public class MyDateTest {
    public static void main(String[] args) {
        MyDate md1 = new MyDate(2026,11,9);
        MyDate md2 = new MyDate(2026,11,9);
        System.out.println(md1.toString());
        System.out.println(md1 == md2);


        String s1 = new String("Hello World");
        String s2 = new String("Hello World");
        System.out.println(s1.equals(s2));

    }
}
