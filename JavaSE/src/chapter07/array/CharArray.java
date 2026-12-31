package chapter07.array;

public class CharArray {
    public static void main(String[] args) {
        // char 타입의 기본 값: '\u0000'
        char [] alphabets = new char[26];
        char start = 'A';

//알파벳 26글자 초기화
        for (int i = 0; i <alphabets.length; i++) {
            alphabets[i] = start++;
        } //for

        for(char c : alphabets){
            System.out.print(c+ " ");
        }
    } //main
}
