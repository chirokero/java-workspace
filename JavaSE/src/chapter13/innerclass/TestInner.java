package chapter13.innerclass;


class Outer {
    private int c;
    public int getC(){
        return c;
    }

    public class Inner {
        public void count(){
            c++;
        }// count
    }// inner class
}
public class TestInner {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        // Outer.Inner inner = new Outer().new Inner();
        inner.count();
        System.out.println("c: "+outer.getC());
    }
}
