package Streams;

import java.util.*;
import java.util.stream.Collectors;

class Laptop {
    private int RAM;
    private int graphicCardCapacity;
    private String model;
    private int hardDiskSize;
    private Date manufacturingDate;

    Laptop(int RAM, int graphicCardCapacity, String model, int hardDiskSize, Date manufacturingDate) {
        this.RAM = RAM;
        this.graphicCardCapacity = graphicCardCapacity;
        this.model = model;
        this.hardDiskSize = hardDiskSize;
        this.manufacturingDate = manufacturingDate;
    }

    public int getRAM() {
        return RAM;
    }

    public int getGraphicCardCapacity() {
        return graphicCardCapacity;
    }

    public String getModel() {
        return model;
    }

    public int getHardDiskSize() {
        return hardDiskSize;
    }

    public Date getManufacturingDate() {
        return manufacturingDate;
    }

    // Setters
    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public void setGraphicCardCapacity(int graphicCardCapacity) {
        this.graphicCardCapacity = graphicCardCapacity;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setHardDiskSize(int hardDiskSize) {
        this.hardDiskSize = hardDiskSize;
    }

    public void setManufacturingDate(Date manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
    }
}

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

class Department {
    private final String name;
    private final List<Employee> employees;

    Department(String name, List<Employee> employees) {
        this.name = name;
        this.employees = employees;
    }

    String getName() {
        return name;
    }

    List<Employee> getEmployees() {
        return employees;
    }
}

public class Assignment {
    public static void main(String[] args) {
        Employee e1 = new Employee("ABC", "IT", "M");
        Employee e2 = new Employee("DEF", "HR", "F");
        Employee e3 = new Employee("AHI", "IT", "M");
        Employee e4 = new Employee("JKL", "HR", "F");
        Employee e5 = new Employee("ANO", "SALES", "M");
        Employee e6 = new Employee("BML", "IT", "F");
        Employee e7 = new Employee("LNB", "HR", "M");
        Employee e8 = new Employee("ONO", "SALES", "F");
        Employee e9 = new Employee("AMI", "IT", "M");
        Employee e10 = new Employee("JWDL", "HR", "F");
        Employee e11 = new Employee("ANEEO", "SALES", "M");

        Department it = new Department("IT", Arrays.asList(e1, e3, e7, e9));
        Department hr = new Department("HR", Arrays.asList(e2, e4, e6, e8));
        Department sales = new Department("SALES", Arrays.asList(e5, e10, e11));

        List<Department> departments = Arrays.asList(it, hr, sales);

        List<Employee> allEmployees = departments.stream()
                .flatMap(d -> d.getEmployees().stream())
                .toList();

        for (Employee e : allEmployees) {
            System.out.println(e.getName() + " " + e.getDepartment());
        }

        System.out.println("-------------------------------------");

        List<Employee> startsWithA = allEmployees.stream()
                .filter(e -> e.getName().charAt(0) == 'A')
                .toList();

        for (Employee e : startsWithA) {
            System.out.println(e.getName() + " " + e.getDepartment());
        }

        System.out.println("-------------------------------------");

        List<Employee> sortedByName = allEmployees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .toList();

        for (Employee e : sortedByName) {
            System.out.println(e.getName() + " " + e.getDepartment());
        }

        System.out.println("-------------------------------------");

        System.out.println(allEmployees.stream().sorted(Comparator.comparing(Employee::getName))
                .collect(Collectors.groupingBy(w -> w.getName().charAt(0),
                        Collectors.mapping(Employee::getName, Collectors.toList()))));

        System.out.println("-------------------------------------");

        // System.out.println(allEmployees.stream());

        System.out.println("-------------------------------------");

        System.out.println("-------------------------------------");

        String word = "sfgfdsdhnsdjndjdndjnj";

        Map<Character, Long> sortedFrequencyMap = word.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()));

        System.out.println(sortedFrequencyMap);

        System.out.println("-------------------------------------");

        System.out.println(
                allEmployees.stream()
                        .collect(Collectors.groupingBy(
                                e -> Objects.equals(e.getGender(), "M") ? "Male" : "Female",
                                Collectors.mapping(
                                        e -> (Objects.equals(e.getGender(), "M") ? "Mr. " : "Mrs. ") + e.getName(),
                                        Collectors.joining(", ")))));

        System.out.println("-------------------------------------");

        Laptop l1 = new Laptop(8, 2, "Ultra 5", 512, new Date(120, Calendar.JUNE, 15));
        Laptop l2 = new Laptop(16, 4, "Ultra 7", 1024, new Date(121, Calendar.MARCH, 10));
        Laptop l3 = new Laptop(32, 8, "Ultra 7", 512, new Date(122, Calendar.NOVEMBER, 5));
        Laptop l4 = new Laptop(8, 1, "Ultra 5", 256, new Date(119, Calendar.SEPTEMBER, 20));
        Laptop l5 = new Laptop(12, 6, "Acer Predator", 2048, new Date(123, Calendar.FEBRUARY, 12));
        Laptop l6 = new Laptop(64, 12, "MSI Gaming", 4096, new Date(124, Calendar.AUGUST, 25));
        Laptop l7 = new Laptop(4, 0, "Asus VivBook", 128, new Date(118, Calendar.APRIL, 30));

        List<Laptop> laps = Arrays.asList(l1, l2, l3, l4, l5, l6, l7);

        laps.stream()
                .filter(l -> l.getRAM() >= 16).filter(l -> l.getGraphicCardCapacity() >= 2)
                .forEach(System.out::println);

        System.out.println("-------------------------------------");

        System.out.println(laps.stream().collect(Collectors.groupingBy(Laptop::getModel)));

        System.out.println("-------------------------------------");

        System.out.println("-------------------------------------");

    }
}
