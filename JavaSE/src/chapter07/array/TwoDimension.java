package chapter07.array;

public class TwoDimension {
    public static void main(String[] args) {
        int num [][] = {{1,2,3},
                        {4,5,6}};
// 행의 값이 전체 배열의 크기
        // num.length : 전체 배열의 크기(== 행 크기)
        // num[i].length : 서브 배열의 크기 (== 각 행의 열 크기)
        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                System.out.print(num[i][j] + " ");
            } // inner for
            System.out.println();
        } // outer for
    } //main
} //class
