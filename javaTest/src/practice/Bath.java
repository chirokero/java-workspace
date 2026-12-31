package practice;

public class Bath {
    public static void main(String[] args) {
        boolean weekend = false;
        int nights = 6;

        if (weekend || nights >= 5) {
            System.out.println("무료 목욕");
        } else {
            System.out.println("목욕 5000원");
        }
    }
}
