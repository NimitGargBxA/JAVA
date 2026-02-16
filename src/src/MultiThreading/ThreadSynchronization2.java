package MultiThreading;

class Sync {
    synchronized void display() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("Thread : " + Thread.currentThread().getName() + " " + i);
        }
    }
}

public class ThreadSynchronization2 {
    public static void main(String[] args) {
        Sync s = new Sync();
        Thread t1 = new Thread(s::display);
        Thread t2 = new Thread(s::display);

        // Synchronization is on object level so if i create two different objects for 2
        // different threads, Sync wont work.

        t1.start();
        t2.start();
    }
}
