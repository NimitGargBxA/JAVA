//package MultiThreading;
//
//import java.util.concurrent.BlockingQueue;
//import java.util.concurrent.LinkedBlockingQueue;
//
//class Problem {
//    private final BlockingQueue<Integer> blockingQueue;
//    private int counter = 0;
//    Problem() {
//        this.blockingQueue = new LinkedBlockingQueue<>(5);
//    }
//
//    public void producer() {
//        try {
//            while (counter < 10) {
//                counter++;
//                blockingQueue.put(counter);
//                System.out.println("Producer Thread: " + Thread.currentThread().getName() +
//                        " produced " + counter + " Queue size: " + blockingQueue.size());
//            }
//        } catch (InterruptedException e) {
//            System.out.println(e.getMessage());
//        }
//    }
//
//    public void consumer() {
//        while (true) {
//            if (counter >= 10) {
//                break;
//            } else if (counter > 0 && blockingQueue.size() > 3){
//                Integer val = blockingQueue.poll();
//                System.out.println("Consumer Thread: " + Thread.currentThread().getName() +
//                        " consumed " + val + " Queue size: " + blockingQueue.size());
//            }
//        }
//    }
//}
//
//public class ProducerConsumerProblem {
//    public static void main(String[] args) {
//        Problem problem = new Problem();
//        new Thread(problem::producer, "Producer").start();
//        new Thread(problem::consumer, "Consumer").start();
//    }
//}


package MultiThreading;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class Problem {
    private final BlockingQueue<Integer> blockingQueue = new LinkedBlockingQueue<>(5);
    private static final int limit = 10;

    public void producer() {
        try {
            for (int i = 1; i <= limit; i++) {
                blockingQueue.put(i);
                System.out.println("Producer Thread: " + Thread.currentThread().getName() +
                        " produced " + i + " Queue size: " + blockingQueue.size());
            }
            blockingQueue.put(-1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void consumer() {
        try {
            while (true) {
                Integer val = blockingQueue.take();
                if (val == -1) break;
                System.out.println("Consumer Thread: " + Thread.currentThread().getName() +
                        " consumed " + val + " Queue size: " + blockingQueue.size());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class ProducerConsumerProblem {
    public static void main(String[] args) {
        Problem problem = new Problem();
        Thread producer = new Thread(problem::producer, "Producer");
        Thread consumer = new Thread(problem::consumer, "Consumer");

        producer.start();
        consumer.start();
    }
}
