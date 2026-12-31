

import java.util.function.Predicate;

public class LambdaTest2 {
    public static void main(String[] args) {
        int nums [] = {29, 30, 34, 32, 30, 31, 28, 29, 40, 35};
        System.out.printf("30 이상인 데이터 갯수: %d개", numCheck(nums, a -> a>=30));
        System.out.println();
        System.out.printf("짝수인 데이터 갯수: %d개", numCheck(nums, a -> a%2 == 0));

    }

    // Predicate는 1개의 제네릭 타입 인자를 받아서 boolean을 리턴하는 test 추상 메서드를 가지고 있는 함수형 인터페이스이다.
    static int numCheck(int data[], Predicate<Integer> p){
        int num = 0;
        for(int d : data){
            if(p.test(d)) num++;
        }
        return num;
    }//numCheck
}