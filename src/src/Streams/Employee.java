package Streams;

class Employee {
    private final String name;
    private final String department;
    private final String gender;

    Employee(String name, String department, String gender) {
        this.name = name;
        this.department = department;
        this.gender = gender;
    }

    String getName() {
        return name;
    }

    String getDepartment() {
        return department;
    }

    String getGender() {
        return gender;
    }
}
