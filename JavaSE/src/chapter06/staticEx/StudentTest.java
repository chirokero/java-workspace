package chapter06.staticEx;

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setStudentName("홍길동");
        System.out.println("현재 시리얼 번호:"+Student.serialNum);
        System.out.printf("%s학생의 학번은 %d입니다.",s1.getStudentName(),s1.getStudentID());
        System.out.println();

        Student s2 = new Student();
        s2.setStudentName("김철수");
        System.out.printf("%s학생의 학번은 %d입니다.",s2.getStudentName(),s2.getStudentID());
    }
}
