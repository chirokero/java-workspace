package chapter06.staticEx;

public class Student {

public static int serialNum = 1000;
private int studentID;
private String studentName;

public Student(){ //기본생성자
    serialNum++;
    studentID = serialNum;

}

    public static int getSerialNum() {
        return serialNum;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getStudentName() {
        return studentName;
    }


    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }


}
