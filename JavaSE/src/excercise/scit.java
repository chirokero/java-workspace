package excercise;

import javax.swing.*;

public class scit {
    public static void main(String[] args) {

        String c = JOptionPane.showInputDialog("100m 를 몇 초에 뛰어요?");
        int seconds = Integer.parseInt(c);

        int run = 6000 / seconds;
    }
}
