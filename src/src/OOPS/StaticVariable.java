package OOPS;

class Employee {
    static int id = 0;

    int getId(){
        return ++id;
    }
}

public class StaticVariable {
    public static void main() {
        Employee e1 = new Employee();
        System.out.println(e1.getId());

        Employee e2 = new Employee();
        System.out.println(e2.getId());

        Employee e3 = new Employee();
        System.out.println(e3.getId());
    }
}


