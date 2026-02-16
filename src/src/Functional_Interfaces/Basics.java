package Functional_Interfaces;

interface Accolite {
    void display(String name);
}

public class Basics {
    public static void main(String[] args) {
        Accolite accolite = new Accolite() {
            @Override
            public void display(String name) {
                System.out.println("Printing name: " + name);
            }
        };

        accolite.display("Nimit");
    }
}
