package chapter08.school;

public class Employee extends Person {
    private String dept; // 부서

    public Employee(String name, int age, String dept) {
        super(name, age);
        this.dept = dept;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", 부서:%s", dept);
    }
}