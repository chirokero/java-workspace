package chapter08.inheritance.b;

import chapter08.inheritance.a.B;

public class D  extends B {
    void test(){
        // super = 부모클래스의 멤버(변수, 메서드)를 호출하는 키워드
        // 다른 패키지에서 하위 클래스에서 상속된 멤버로만 접근 가능
        super.test2();



        B b = new B();
        //다른 패키지의 하위 클래스에서 부모클래스의 인스턴스로는 접근이 불가능하다
//        b.test2();

    } // 메서드
} // 클래스
