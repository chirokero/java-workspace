package chapter13.lambda;

public class LambdaTest1 {
    public static void main(String[] args) {
        int nums [] = {29, 30, 34, 32, 30, 31, 28, 29, 40, 35};
        // nums 배열에 있는 값 중 30이상의 데이터 갯수 구하기
        // Test-1
        NumFilterImple n = new NumFilterImple();
//        System.out.printf("30이상 데이터 갯수:%d개", check(nums, n));

        // Test-2: 익명 클래스를 이용하는 방법
//        System.out.printf("30이상 데이터 갯수:%d개", check(nums, new NumFilter() {
//            @Override
//            public boolean numCheck(int a) {
//                return a >= 30;
//            }
//        }));

        // Test-3: 람다식 사용(1)
//        NumFilter filter = a -> a>=30;
//        System.out.printf("30이상 데이터 갯수:%d개", check(nums,filter));

        // Test-4: 람다식 사용(2)
        System.out.printf("30이상 데이터 갯수:%d개", check(nums,a->a>=30));
    }//main

    // data 배열에 포함된 값 중 filter 조건에 맞는 데이터 수를 구하는 메서드
    static int check(int data[], NumFilter filter){
        int num = 0;
        for(int d : data){
            if(filter.numCheck(d)) num++;
        }//for
        return num;
    }//check
}


// Test-1: 이름이 있는 클래스를 사용하는 방법
class NumFilterImple implements NumFilter {

    @Override
    public boolean numCheck(int a) {
        return a >= 30;
    }
}

@FunctionalInterface
interface NumFilter {
    boolean numCheck(int a);
}