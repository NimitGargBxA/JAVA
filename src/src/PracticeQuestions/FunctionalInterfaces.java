package PracticeQuestions;

@FunctionalInterface
interface Calculator {
    int operate(int a, int b);
}

public class FunctionalInterfaces {
    Calculator c = Integer::sum;
    Calculator c1 = (a, b) -> a * b;

    public static void main(String[] args) {
        FunctionalInterfaces fi = new FunctionalInterfaces();

        System.out.println("Sum: " + fi.c.operate(5, 3));   // Output: 8
        System.out.println("Product: " + fi.c1.operate(5, 3)); // Output: 15
    }
}

