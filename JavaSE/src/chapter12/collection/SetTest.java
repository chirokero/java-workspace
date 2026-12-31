package chapter12.collection;

import java.util.HashSet;
import java.util.Iterator;

public class SetTest {
    public static void main(String[] args) {
        HashSet<Member> hs = new HashSet<>();
        Member m1 = new Member(202601, "홍길동");
        Member m2 = new Member(202602, "사오정");
        Member m3 = new Member(202603, "저팔계");
        Member m4 = new Member(202603, "저팔계");

        System.out.println(m3.equals(m4));

        hs.add(m1);
        hs.add(m2);
        hs.add(m3);
        System.out.println(hs.add(m4));

//        System.out.println(hs); // 순서를 고려해서 저장하지 않는다.
//        System.out.println(hs.get(1)); // 위치값을 이용해서 저장된 값을 읽을 수 없다.
        Iterator<Member> i = hs.iterator();
        while(i.hasNext())
            System.out.println(i.next());
    }
}
