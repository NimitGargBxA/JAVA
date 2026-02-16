package MultiThreading;

// Another way to create Threads
class NewThread extends Thread {
    public void run() {
        System.out.println("Hello");
    }
}

public class ThreadCreation {
    public static void main(String[] args) {
        Thread t = new Thread(() -> System.out.println("Hi"));
        System.out.println("1");
        t.start();
        System.out.println("2");

        NewThread nt = new NewThread();
        System.out.println("3");
        nt.start();
        System.out.println("4");
    }
}
