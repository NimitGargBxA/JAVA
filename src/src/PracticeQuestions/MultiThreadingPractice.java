package PracticeQuestions;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MultiThreadingPractice {
    public static void main(String[] args) throws Exception {
        ExecutorService ex = Executors.newFixedThreadPool(2);
        Runnable r = () -> {
            System.out.print("Runnable: ");
            for (int i = 1; i <= 5; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        };

        Callable<Integer> c = () -> {
            int sum = 0;
            for (int i = 1; i <= 5; i++) {
                sum += i;
            }
            return sum;
        };

        ex.submit(r);
        Future<Integer> future = ex.submit(c);
        System.out.println("Callable Sum: " + future.get());
        ex.shutdown();
    }
}
