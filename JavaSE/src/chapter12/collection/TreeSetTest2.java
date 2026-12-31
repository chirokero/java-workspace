package chapter12.collection;

import java.util.TreeSet;

public class TreeSetTest2 {
    public static void main(String[] args) {
        TreeSet<Member> ts = new TreeSet<>();
        Member m1 = new Member (202601,"홍길동");
        Member m2 = new Member (202602,"사오정");
        Member m3 = new Member (202603,"저팔계");

        ts.add(m1);
        ts.add(m2);
        ts.add(m3);

        for(Member m : ts) {
            System.out.println(m);
        }
    }
}
