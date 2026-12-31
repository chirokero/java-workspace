package chapter12.collection;

import java.util.HashMap;

public class MapTest {
    public static void main(String[] args) {
        HashMap<String, String> hm = new HashMap<>();
        hm.put("name", "홍길동");
        hm.put("addr", "강남구 삼성동");
        hm.put("age", "23");
        // 키는 중복될 수 없다.
        // 같은 키로 다른 값을 저장하면 이전 값을 덮어 씌운다.
        hm.put("age", "24");
        System.out.println(hm.keySet()); // 키 값만 출력
        System.out.println(Integer.parseInt(hm.get("age"))+10);
        hm.remove("addr");
        System.out.println(hm);
    }
}
