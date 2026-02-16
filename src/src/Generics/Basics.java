package Generics;

import java.util.ArrayList;
import java.util.List;

class Student {
    private int sid;
    private String name;
    private int marks;

    public Student(int sid, String name, int marks) {
        this.marks = marks;
        this.name = name;
        this.sid = sid;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
}

public class Basics {
    public static void main(String[] args) {
//        Here we are not passing the types but still it won't show any error here
//        Because It doesn't know which type to consider so it avoids type safety
//        List user = new ArrayList();
//        user.add("AF");
//        user.add(12);
//        System.out.println(user); // Output: [AF, 12]

        List<Student> students = new ArrayList<>();
        Student s1 = new Student(1, "abc", 30);
        Student s2 = new Student(2, "sgss", 60);

        students.add(s1);
        students.add(s2);
//        students.add(111);
//        It won't allow this because we have used type Student for list so we cannot insert an integer instead.

        for(Student s: students){
            System.out.println(s.getName());
        }
    }
}
