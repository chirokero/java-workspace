package practice;

public class Lockers {
    public static void main(String[] args) {

        String[] names = {"콩이", "보리", "나비"};
        System.out.println(names[0]);
        System.out.println(names.length);

        for (int i = 0; i < names.length; i++) {
            System.out.println(i + ": " + names[i]);
        }
    }
}
