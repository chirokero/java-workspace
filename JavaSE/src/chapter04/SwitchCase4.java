package chapter04;

public class SwitchCase4 {
    public static void main(String[] args) {
        String medal = "Gold";

        String message = switch(medal) {
            case "Gold" -> "금메달입니다.";
            case "Silver" -> "은메달입니다.";
            case "Bronze" -> "동메달입니다.";
            default -> "메달이 없습니다.";
        }; //switch

        System.out.println(message);
        } // main
    } // class
