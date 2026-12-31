package chapter05.classPart;

public class Emlpoyee {
    String name; //이름
    String address; //주소
    int salary; //급여
    String grade; //직급

    public Emlpoyee(String name, String address, int salaty, String grade) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.grade = grade;
    }

    // 생성자 오버로딩 (중복정의, 기존 생성자와 반드시 매개변수 목록이 달라야 한다.)
    public Emlpoyee(String name, String address) {
        this.name = name;
        this.address = address;
        this.salary = 100;
        this.grade = "사원";
    }

    public void showEmployeeInfo() {
        System.out.printf("이름:%s, 주소:%s, 급여:%d, 직급:%s%n", name, address, salary, grade);
    }
}