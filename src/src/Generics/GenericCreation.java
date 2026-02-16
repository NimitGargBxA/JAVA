package Generics;

class Vessel<E> {
    private E size;

    public E getSize() {
        return size;
    }

    public void setSize(E size) {
        this.size = size;
    }
}

public class GenericCreation {
    static void main(String[] args) {
        Vessel<Integer> v1 = new Vessel<>();
        v1.setSize(10);

        Vessel<Double> v2 = new Vessel<>();
        v2.setSize(15.50);
    }
}

