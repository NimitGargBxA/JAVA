package Functional_Interfaces;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableTutorial {
    public static void main(String[] args) throws Exception {
        Callable<String> task = () -> {
            Thread.sleep(1000); // simulate work
            return "Result from " + Thread.currentThread().getName();
        };

        String result = task.call(); // direct call
        System.out.println(result);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        Callable<Integer> task1 = () -> {
            System.out.println("Calculating sum in " + Thread.currentThread().getName());
            return 10 + 20;
        };

        Future<Integer> future = executor.submit(task1);
        System.out.println("Doing other work...");

        Integer result1 = future.get();
        System.out.println("Result: " + result1);

        executor.shutdown();

        List<Callable<String>> tasks = Arrays.asList(() -> "Task1 result", () -> "Task2 result", () -> "Task3 result");
        List<Future<String>> futures = executor.invokeAll(tasks);
        for (Future<String> f : futures) {
            System.out.println(f.get());
        }
        executor.shutdown();
    }
}