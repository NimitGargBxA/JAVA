package Functional_Interfaces;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableTutorial {
    static void main(String[] args) {
        List<EmployeeComparable> employees = Arrays.asList(
                new EmployeeComparable("Alice", 30),
                new EmployeeComparable("Bob", 25),
                new EmployeeComparable("Charlie", 35)
        );

        Collections.sort(employees); // uses compareTo
        employees.forEach(e -> System.out.println(e.name + " - " + e.age));
    }
}
