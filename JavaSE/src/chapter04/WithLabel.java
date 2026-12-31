package chapter04;

public class WithLabel {
    public static void main(String[] args) {

        label1: // 반복문 앞에만 올 수 있음 / 콜론으로 끝나야 함
        for (int i = 0; i < 4; i++) {
            label2:
            for (int j = 0; j < 4; j++) {
                if(j == 2){ // j가 2가 되는 순간 컨티뉴
                    continue label2;
                } else if (i == 2){
                    break label1;
                } //else if
                System.out.printf("i=%d, j=%d%n", i,j);
            }  //inner for
        } //outer for
    }
}
