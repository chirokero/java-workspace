package chapter12.collection;

import java.util.Arrays;
import java.util.Comparator;

public class ComparatorTest {
    public static void main(String[] args) {
        Student students [] = {new Student("홍길동",25), new Student("사오정", 21), new Student("저팔계",30)};
        Arrays.sort(students, new NameComparator());
        for(Student s:students)
            System.out.println(s);
    }//main
}//class

class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return o1.name.compareTo(o2.name);
    }
}

class Student implements Comparable<Student> {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("이름:%s, 나이:%d",name, age);
    }

    @Override
    public int compareTo(Student o) {
        return this.age - o.age;
    }
}