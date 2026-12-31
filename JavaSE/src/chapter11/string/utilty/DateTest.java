package chapter11.string.utilty;

import java.util.Date;

public class DateTest {
    public static void main(String[] args) {
        Date d = new Date();
        System.out.println(d);
        System.out.println(1900 + d.getYear());
        System.out.println(d.getTime());
    }
}
