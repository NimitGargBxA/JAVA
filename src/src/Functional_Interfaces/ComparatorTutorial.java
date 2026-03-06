package Functional_Interfaces;

import java.util.*;

public class ComparatorTutorial {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 30),
                new Employee("Bob", 25),
                new Employee("Charlie", 35)
        );

        employees.sort(Comparator.comparingInt(e -> e.age));
        employees.forEach(e -> System.out.println(e.name + " - " + e.age));
        employees.sort(Comparator.comparing(Employee::getName));
        employees.forEach(e -> System.out.println(e.name + " - " + e.age));
        employees.sort(
                Comparator.comparing(Employee::getName)
                        .thenComparing(Employee::getAge)
        );
        employees.forEach(e -> System.out.println(e.name + " - " + e.age));
        employees.sort(Comparator.comparingInt(Employee::getAge).reversed());
        employees.forEach(e -> System.out.println(e.name + " - " + e.age));
    }
}