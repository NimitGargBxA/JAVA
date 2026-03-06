package Functional_Interfaces;

public class EmployeeComparable implements Comparable<EmployeeComparable> {
    String name;
    int age;

    EmployeeComparable(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(EmployeeComparable other) {
        return this.age - other.age;
    }
}