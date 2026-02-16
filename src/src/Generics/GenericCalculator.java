package Generics;

import static java.lang.Math.abs;

interface Human {
    int getId();
    String getName();
}

class Stud implements Human {
    private int id;
    private String name;

    Stud(int id, String name){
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

class Teacher implements Human{
    private int id;
    private String name;

    Teacher(int id, String name){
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

class Calculator <S extends Human, T extends Human> {
    public void add (S o1, T o2){
        int sid = o1.getId();
        int tid = o2.getId();

        System.out.println("Ids: " + (sid + tid));
        System.out.println("Names Combined: " + (o1.getName() + o2.getName()));
    }

    public void subtract (S o1, T o2){
        int sid = o1.getId();
        int tid = o2.getId();
        System.out.println("Ids: " + abs(sid - tid));
    }

    public void multiply (S o1, T o2){
        int sid = o1.getId();
        int tid = o2.getId();
        System.out.println("Ids: " + (sid * tid));
    }


}
public class GenericCalculator {
    public static void main(String[] args) {
        Stud s = new Stud(1, "ABC");
        Teacher t = new Teacher(2, "DEF");

        Calculator<Stud, Teacher> c = new Calculator<Stud, Teacher>();
        c.add(s, t);
        c.subtract(s, t);
        c.multiply(s, t);
    }
}
