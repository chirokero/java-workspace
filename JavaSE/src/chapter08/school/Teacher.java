package chapter08.school;

public class Teacher extends Person {
    private String subject; // 교과목

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + String.format(", 과목:%s",subject);
    }
}