package chapter03;

public class OperationEx1 {
    public static void main(String[] args) {
        int i = 10;
        int j = 5;
        int k = ++i + j--;
        System.out.println("i=" + i + ",J=" + j + ",k=" +k);
    }
}
