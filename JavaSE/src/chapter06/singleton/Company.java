package chapter06.singleton;

/*
* 싱글톤 디자인 패턴이 적용된 클래스 만들기
* 1. 외부에서 클래스 객체를 생성할 수 없도록 생성자의 접근지정자를 private으로 지정한다.
* 2. 클래스 로딩 타임 시, 자기 자신의 객체가 자동으로 생성되도록 한다.
* 3. 생성된 객체를 외부에서 읽을 수 있는 getter를 제공한다.
* */

public class Company {
    private static Company c = new Company(); // 멤버변수로 자기 자신의 객체를 생성해서 c라는 객체에 할당함. class 로딩타임시에 읽힘. static이라서
private Company(){} // 이렇게 되면 생성할 수 없슴다이라
public static Company getInstance(){
    return c;

}// 외부에서 생성할 수 없기 때문에 static 으로 선언해야함
}
