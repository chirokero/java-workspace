package chapter13.stream;

import java.util.Arrays;
import java.util.List;

class Student{
int id;
String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}


public class DistinctTest {
    public static void main(String[] args) {
        Student s1 = new Student(100, "홍길동");
        Student s2 = new Student(200, "사오정");
        Student s3 = new Student(100, "홍길동");


        List<Student> students = Arrays.asList(s1, s2, s3);

/*
        students.stream().map(Student::getName).distinct().forEach(System.out::println);
*/

        students.stream().distinct().forEach(System.out::println);

    }
}
