package Functional_Interfaces;

public class Basics {
    public static void main(String[] args) {
        Accolite accolite = name -> System.out.println("Printing name: " + name);
        accolite.display("Nimit");
    }
}