package chapter08.school;

public class Student extends Person {
    private int no; //학번

    public Student(String name, int age, int no){
        super(name, age);
        this.no = no;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getInfo(){
        return super.getInfo() + String.format(", 학번:%d",no);
    }
}