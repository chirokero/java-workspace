package practice;

public class Bank {
    public static void main(String[] args) {

        int money = 0;
        int days = 0;

        while (money < 10000) {
            days ++;
            money = money + 3000;
            System.out.println(days + "일: " + money + "원");
        }
        System.out.println(days + "일 걸렸어요");
    }
    }

