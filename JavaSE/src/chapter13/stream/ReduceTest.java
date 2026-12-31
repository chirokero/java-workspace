package chapter13.stream;

import java.util.Arrays;
import java.util.List;

public class ReduceTest {
    public static void main(String[] args) {

        List <Integer>data = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        System.out.println(data);

        //reduce(초기값, (누적자, 현재 값) -> 처리식)
        //int acc = 0;
        //acc += num;

        int sum = data.stream().reduce(0,(acc,num)-> acc + num);
        System.out.println("합계: " + sum);

        List<Integer> data2 = Arrays.asList(-3, -1,2,4,-5);
        int absSum = data2.stream().reduce(0, (acc,num)->acc + Math.abs(num));
        System.out.println("절댓값 합: "+absSum);



    }
}
