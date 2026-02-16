abstract class Shape {
    abstract void printName();

    void printDetails(){
        System.out.println("We are in class Shape");
    }
}

class Circle extends Shape {
    String color;

    void printName(){
        System.out.println("Shape is: Circle");
    }

    Circle(String color){
        this.color = color;
    }

    void printDetails(){
        super.printDetails();
        System.out.println("We are in class Circle and color is : " + color);
    }
}

class Square extends Shape {
    String color;

    Square(String color){
        this.color = color;
    }
    void printName(){
        System.out.println("Shape is: Square");
    }

    void printDetails(){
        super.printDetails();
        System.out.println("We are in class Square and color is : " + color);
    }
}

public class Practice3 {
    static void main() {
        Shape s = new Circle("Yellow");
        s.printDetails();
        s.printName();

        Shape s1 = new Square("Red");
        s1.printName();
        s1.printDetails();
    }
}
