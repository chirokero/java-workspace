package chapter12.collection;

import java.util.TreeSet;

public class TreeSetTest1 {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        ts.add("홍길동");
        ts.add("사오정");
        ts.add("저팔계");

        for(String s : ts){
            System.out.println(s);
        }//for
    }
}