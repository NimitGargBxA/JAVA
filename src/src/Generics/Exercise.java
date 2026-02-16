package Generics;

class Container<E> {
    private E item;
    private String name;
    private int capacity;

    public Container(String name, int capacity, E item) {
        this.name = name;
        this.capacity = capacity;
        this.item = item;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public E getItem() {
        return item;
    }

    public void setItem(E item) {
        this.item = item;
    }
}

class Solid {
    private String name;
    private int capacity;
    private String type;

    public Solid(String name, int capacity, String type) {
        this.name = name;
        this.capacity = capacity;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

class Liquid {
    private String name;
    private int volume;

    public Liquid(String name, int volume) {
        this.name = name;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
}

public class Exercise {
    public static void main(String[] args) {
        Solid s = new Solid("Iron", 20, "Metal");
        Container<Solid> solidContainer = new Container<>("Metal Box", 50, s);

        Liquid l = new Liquid("Water", 10);
        Container<Liquid> liquidContainer = new Container<>("Bottle", 15, l);

        System.out.println(solidContainer);
        System.out.println(liquidContainer);
    }
}
