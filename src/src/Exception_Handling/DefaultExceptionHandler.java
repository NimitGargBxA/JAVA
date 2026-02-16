package Exception_Handling;

public class DefaultExceptionHandler {
    public static void divide() {
        int a = 4;
        int b = 0;
        System.out.println(a / b);
    }

    static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {
            System.out.println("Exception caught: " + exception);
            System.out.println("Good night");
        });
        divide();
    }
}
