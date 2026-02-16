package OOPS;

class Car {
    private String name;
    private int noOfSeats;

    Car(){
        System.out.println("Inside car");
    }

    Car(String name, int noOfSeats){
        this.name = name;
        this.noOfSeats = noOfSeats;
    }

    void setName(String name){
        this.name = name;
    }

    void setNoOfSeats(int noOfSeats){
        this.noOfSeats = noOfSeats;
    }

    String getName(){
        return name;
    }

    int getNoOfSeats(){
        return noOfSeats;
    }
}

class Honda extends Car {
    private String type;

    Honda(){
        super();
        System.out.println("Inside OOPS.Honda");
    }

    Honda(String name, int noOfSeats, String type){
        super(name, noOfSeats);
        this.type = type;
    }

    void getDetails(){
        System.out.println(this.getName());
        System.out.println(this.getNoOfSeats());
        System.out.println(this.type);
    }

    void setType(String type){
        this.type = type;
    }

    String getType(){
        return type;
    }
}

class A {
    int var = 1;
}

class Encapsulation extends A {
    int var = 2;

    public static void main(String[] args) {
        A a = new Encapsulation();
        System.out.println(((Encapsulation)a).var);
        System.out.println(a.var);
    }
}

//public class OOPS.Encapsulation {
//    public static void main(String[] args) {
////        OOPS.Car c = new OOPS.Car();
////        c.setName("BMW");
////        c.setNoOfSeats(4);
////        System.out.println(c.getName());
////        System.out.println(c.getNoOfSeats());
////
////        OOPS.Car c2 = new OOPS.Car();
////        c2.setName("Mercedes");
////        c2.setNoOfSeats(2);
////        System.out.println(c2.getName());
////        System.out.println(c2.getNoOfSeats());
////
////        OOPS.Car c3 = new OOPS.Car("Audi", 4);
////        System.out.println(c3.getName());
////        System.out.println(c3.getNoOfSeats());
////
////        OOPS.Honda h1 = new OOPS.Honda();
////        h1.setType("Bike");
////        h1.setName("OOPS.Honda Bike");
////        h1.setNoOfSeats(1);
////        System.out.println(h1.getName());
////        System.out.println(h1.getNoOfSeats());
////        System.out.println(h1.getType());
////
////        OOPS.Honda h2 = new OOPS.Honda("OOPS.Honda OOPS.Car", 4, "OOPS.Car");
////        h2.getDetails();
//
//
//
//    }
//}
