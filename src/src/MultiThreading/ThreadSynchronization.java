package MultiThreading;

public class ThreadSynchronization {
    public static void main(String[] args) throws InterruptedException {
        int n = 10;

        Thread t1 = new Thread(() -> {
            for (int i = 2; i <= n; i += 2) {
                System.out.println("Even " + Thread.currentThread().getName() + " " + i);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= n; i += 2) {
                System.out.println("Odd " + Thread.currentThread().getName() + " " + i);
            }
        });

        t1.start();
        // Thread is only created when we call start methods, if we directly call run method it will use main thread only.
        t1.join(); // This will help in synchronization - t2 will only join after t1 is completed
        t2.start();
    }
}
