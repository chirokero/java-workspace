package chapter13.lambda;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class LambdaTest3 {
    public static void main(String[] args) {
        // BiFunction<T, U, R> : 서로 다른 타입 T, U를 받아서 R타입을 반환
        BiFunction<Integer, Double, Double> add = (a, b) -> a + b;
        System.out.println(add.apply(10, 20.2));   // 30.2

        BiFunction<String, Integer, Boolean> stringLengthCheck = (str, num) -> str.length() > num;
        System.out.println(stringLengthCheck.apply("Hello World", 10));   // true

        // BinaryOperator<T> : 같은 타입 T 두 개를 받아 같은 타입 T를 반환
        BinaryOperator<Integer> add2 = (a, b) -> a + b;
        System.out.println(add2.apply(10, 20));   // 30
    }
}
