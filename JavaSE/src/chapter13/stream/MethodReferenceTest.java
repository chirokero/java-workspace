package chapter13.stream;


import java.util.function.Function;

/*
* 메서드 참조는 메서드를 값으로 정의하여 메서드 자체를 인수로 전달하는
* 방법으로 람다식을 더 간결하게 표현할 수 있는 기능이다.
* 이미 존재하는 메서드를 람다식 대신 참조하는 문법으로 :: 연산자를 사용한다.
* 정적 메서드 참조(Static 으로 선언된), (클래스명::정적메서드이름)
* Integer::parseInt, 람다식으로는 s -> Integer.parseInt(s)
* 특정 객체의 인스턴스 메서드 참조(객체참조변수::인스턴스메서드명)
* - s::toUpperCase, 람다식으로 표현: s-> s.toUpperCase()
* 임의 객체(특정되지 않은 객체)의 인스턴스 메서드 참조(클래스명::인스턴스메서드명) - String::toUpperCase
* 생성자 참조 : ArrayList :: new, 람다식으로 표현: () -> new ArrayList()
* */
public class MethodReferenceTest {
    public static void main(String[] args) {
        int nums [] = {29, 30, 34, 32, 30, 31, 28, 29, 40, 35};

        // 특정 객체의 인스턴스 메서드 참조

        String prefix = "JAVA_";
        Function<String, String> concat = prefix::concat;
        System.out.println(concat.apply("WORLD"));
    }

    static boolean isOver(int num){
        return num >= 30;

    }
}

