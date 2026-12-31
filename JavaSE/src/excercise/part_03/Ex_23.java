package excercise.part_03;

public class Ex_23 {
    public static void main(String[] args) {
        System.out.print("원래 배열: ");
        String[] food = {"브레드", "밀크", "초코", "소세지", "치즈"};

        for (int i = 0; i < food.length; i++) {
            System.out.print(food[i] + " ");
        }
        System.out.println();
        System.out.print("이후 배열: ");
        for (int i = 0; i < food.length; i++){
            System.out.print(food[food.length-i-1] + " ");
        }
    }
    }

