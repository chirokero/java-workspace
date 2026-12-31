import javax.swing.*;

public class BusCheck {

    public static void main(String[] args) {


        JOptionPane.showMessageDialog(null, "지금 뛰면 탈 수 있을까?");

String a = JOptionPane.showInputDialog("정류장까지 몇 m예요?");
String b = JOptionPane.showInputDialog("버스는 몇 분 뒤에 와요?");

int distance = Integer.parseInt(a);
int minutes = Integer.parseInt(b);

int walk = 80;
int run = 200;

if (distance <= walk * minutes) {
    JOptionPane.showMessageDialog(null, "걸어도 돼요. 천천히 가요!");
} else if (distance <= run * minutes) {
    JOptionPane.showMessageDialog(null, "뛰면 타요! 지금 뛰어요!");
        } else {
    JOptionPane.showMessageDialog(null, "다음 차 타요. 숨 고르고 가요.");
        }
    }
}
