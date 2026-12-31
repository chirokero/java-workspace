package chapter11.warpper;

public class WrappterTest1 {
    public static void main(String[] args) {
        int num = 100;

        Integer obj = Integer.valueOf(num);
        int result = obj.intValue();

        System.out.println("obj = " + obj);
        System.out.println("result = " + result);
    }

    public static class WrappterTest2 {
        public static void main(String[] args) {
            // Auto boxing
            Integer num1 = (10);

            int num2 = num1;

        }
    }

    public static class WrappterTest3 {
        String str_num = "123";
    }
}
