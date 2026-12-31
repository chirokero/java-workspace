package excercise.part_01;

public class Ex_17 {
    public static void main(String[] args) {

// 12345 23456
        for (int i = 1; i <= 5; i++) {
            System.out.println("");
            for (int j = i; j <= i+4; j++) {
                System.out.print(j+" ");
            }

        }
        System.out.println();
        for (int i = 0; i < 5; i++) {
            System.out.println();
            for (int j = 0; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.print(" ");
        }

        System.out.println(" ");
        System.out.println(" ");

        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {
                System.out.print(j+" ");
            }
            System.out.println(" ");
        }

        System.out.println();
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == j)
                    System.out.print(j+" ");
                    else
                    System.out.print("0 ");
                }
            System.out.println();
            }

        }
    }

