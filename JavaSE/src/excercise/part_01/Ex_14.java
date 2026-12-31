package excercise.part_01;

import java.util.Scanner;

public class Ex_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("키(cm):");
        double height = sc.nextDouble()/100.0;
        System.out.print("몸무게(kg): ");
        int kg = sc.nextInt();

        double BMI = (kg / (height * height));
        // 로컬 변수는 선언과 동시에 기본 값으로 초기화 한다.
        // 데이터 종류 별 기본값
        // 정수: 0 , 실수: 0.0 , 문자: '\u0000', 문자열(참조형): null"
        String result = null;


        if (BMI < 18.5) {
            result = "저체중";
        } else if (BMI >= 18.5 && BMI < 23) {
            result = "정상";
        } else if (BMI >= 23 && BMI < 25) {
            result = "과체중";
        } else {
            result = "비만";
        } // else

        System.out.printf("BMI 지수: %.2f(%s) ", BMI, result);

    } //main
} // class

