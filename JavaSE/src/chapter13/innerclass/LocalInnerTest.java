package chapter13.innerclass;

class Outer2 {
    int outNum = 100;
    static int sNum = 200;

    Runnable getRunnable(int i){
        int num = 100;

        class MyRunnable implements Runnable{
             int localNum = 10;
             // num = 200; // 로컬 변수는 묵시적으로 상수가 되기 때문에 값을 변경할 수 없게 된다.
             public void run(){
                 System.out.println("i = "+i);
             } //run method
        } // local inner class
        return new MyRunnable();
    } // getRunnablemethod
}


public class LocalInnerTest {
public static void main(String[] args) {

    Outer2 outer = new Outer2();
    Runnable r = outer.getRunnable(10);
    }
}
