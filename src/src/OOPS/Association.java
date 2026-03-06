package OOPS;

class Bike {
    public void ride(String name){
        System.out.println(name + " is riding a bike");
    }
}

class Heart {
    public void pump(String name){
        System.out.println(name + "'s heart is pumping");
    }
}

class Human {
    private String name;
    private final Heart heart;

    Human(String name){
        this.name = name;
        this.heart = new Heart();
    }

    public void rideBike(Bike b){
        System.out.println(name + " is ready");
        b.ride(name);
        heart.pump(name);
    }

    public void setName(String name){
        this.name = name;
    }
}

public class Association {
    static void main() {
        Human h = new Human("Nimit");
        Bike b = new Bike();
        h.rideBike(b);
    }
}
