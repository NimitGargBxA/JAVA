package Streams;

public class Employe {
    private final String name;
    private final String department;
    private final double salary;

    public Employe(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // toString for easy debugging
    @Override
    public String toString() {
        return String.format("Employee{name='%s', dept='%s', salary=%.2f}",
                name, department, salary);
    }
}
