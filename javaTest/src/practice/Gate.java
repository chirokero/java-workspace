package practice;

public class Gate {
    public static void main(String[] args) {

        int age = 5;
        boolean vaccine = true;
        if (age >= 1 && vaccine) {
            System.out.println("놀이방 입장");
        }
        int hour = 22;
        if (hour < 9 || hour > 20) {
            System.out.println("지금은 문 닫았어요");
        }
        System.out.println(!vaccine);
    }
}
