package chapter08.inheritance.a;


public class B {
    void test(){

        A a = new A();
        a.test(); // A클래스의 test()메서드의 접근 지정자는 default이기 때문에 같은 패키지 내 다른 클래스에서도 접근이 가능하다.


//        C c = new C();
//        c.test(); // 현재 클래스와 다른 패키지에 있는 C클래스의 test 메서드는 접근 지정자가 default 이기 때문에 다른 패키지에서는 접근이 불가능하다
// 왜 import 를 해야하는지 연관성? 접근지정자 임폴트의 의미 (alt + Enter)


    }

    protected  void test2(){} //
}
