package excercise.part_03;

public class Ex_23_02 {
    public static void main(String[] args) {
        String s [] = {"브레드", "밀크", "초코", "소세지", "치즈"};
        System.out.print("원래 배열: ");

        for(String food : s){
            System.out.print(food + " ");
        } // for

        System.out.println();
        System.out.print("역순 배열: ");
        for (int i = s.length-1; i >= 0 ; i--) {
            System.out.println(s[i]+" ");
        }
    }
}
