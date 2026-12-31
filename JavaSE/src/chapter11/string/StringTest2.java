package chapter11.string;

public class StringTest2 {
    public static void main(String[] args) {
        String str1 = "java";
        // 문자열의 길이 확인
        // 문자열을 대문자로 변환
        System.out.println(str1.length());
        System.out.println(str1.toUpperCase());

        //-----------------------------------------------------------

        String str2 = "   Hello Java   ";
        System.out.println(str2.strip());
        System.out.println(str2.indexOf("Java"));

        //-----------------------------------------------------------

        String fileName = "report.txt";
        int dot_index = fileName.lastIndexOf('.');
        System.out.println(fileName.lastIndexOf("."));
        System.out.println(fileName.substring(dot_index));
        //-----------------------------------------------------------

        String str3 = "Java is easy and powerful";
        String[] words = str3.split(" ");
        System.out.println(words.length); //
    }
}
