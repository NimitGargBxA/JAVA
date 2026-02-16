package MultiThreading;

class NumberPrinter {
    private int n;
    private int i;

    NumberPrinter(int n) {
        this.n = n;
    }

    public synchronized void evenNumber() {
        while (i <= n) {
            if (i % 2 == 0) {
                System.out.println("Even Thread: " + Thread.currentThread().getName() + " " + i);
                i++;
                notify();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    public synchronized void oddNumber() {
        while (i <= n) {
            if (i % 2 == 1) {
                System.out.println("Odd Thread: " + Thread.currentThread().getName() + " " + i);
                i++;
                notify();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}

public class ThreadsPractice {
    public static void main(String[] args) {
        NumberPrinter np = new NumberPrinter(20);
        Thread t1 = new Thread(np::evenNumber);
        Thread t2 = new Thread(np::oddNumber);

        t1.start();
        t2.start();
    }
}
