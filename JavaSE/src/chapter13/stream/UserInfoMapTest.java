/*
package chapter13.stream;

import java.util.ArrayList;

class UserInfo{
    private String name;
    private int age;

    public UserInfo(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

//두 개 이상의 클래스를 만들 때는 public 이어야함?
public class UserInfoMapTest {
    public static void main(String[] args) {
        UserInfo u1 = new UserInfo("김철수", 30);
        UserInfo u2 = new UserInfo("홍길동", 24);
        UserInfo u3 = new UserInfo("사오정", 50);

        ArrayList <UserInfo> al = new ArrayList<>();
        al.add(u1);
        al.add(u2);
        al.add(u3);

        al.stream().filter(u->u.getAge() >= 30).map(UserInfo::getName).forEach(System.out::printLn);

    }
}
*/
