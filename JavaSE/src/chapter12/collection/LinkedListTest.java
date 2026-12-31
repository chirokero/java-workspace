package chapter12.collection;

import java.util.LinkedList;

public class LinkedListTest {
    public static void main(String[] args) {
        LinkedList<String> l = new LinkedList<>();
        l.add("A");
        l.add("B");
        l.add("C");
        l.add (1,"D");
        System.out.println(l);

        l.addFirst("E");
        System.out.println(l);

    }
}
