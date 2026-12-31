package chapter06.thisEx;
// 하나의 소스코드 안에 두개의 클래스가 실행된다?
class Student{
    private int id;
    private String name;
    private int grade;


    public int getId() {
        return id;
    }

    public Student setId(int id) { // 왜 스튜던트임
        this.id = id;
        return this; // 자기 자신의 객체, 자기 자신을 나타내는 참조변수
    }

    public String getName() {
        return name;
    }

    public Student setName(String name) {
        this.name = name;
        return this;
    }

    public int getGrade() {
        return grade;
    }

    public Student setGrade(int grade) {
        this.grade = grade;
        return this;
    }


    public void showStudentInfo(){
        System.out.printf("%s님의 학번은 %d이고, %d학년입니다.%n",name, id, grade);
    }
}

public class ReturnItSelf {
    public static void main(String[] args) {
        Student s = new Student();
        s.setId(12345).setName("홍길동").setGrade(3).showStudentInfo();
    }
}
