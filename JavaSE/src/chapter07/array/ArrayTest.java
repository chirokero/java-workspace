package chapter07.array;

public class ArrayTest {
    public static void main(String[] args) {
        // 선언 + 생성 + 초기화
        int [] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("배열의 길이: " + num.length); //length -> 필드 / 배열의 길이값

        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]+" ");
        } // for
        System.out.println();
        for (int i : num) {
            System.out.print( i +" ");

        }
    } // main
}
