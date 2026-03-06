package Functional_Interfaces;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RunnableTutorial {
     static void main(String[] args) {
        Thread thread1 = new Thread(new MyTask());
        thread1.start();

        Runnable task = () -> System.out.println("Running with Lambda in " + Thread.currentThread().getName());
        Thread thread2 = new Thread(task);
        thread2.start();

        ExecutorService executor = Executors.newFixedThreadPool(2);
        Runnable task1 = () -> System.out.println("Task1 executed by " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("Task2 executed by " + Thread.currentThread().getName());
        executor.submit(task1);
        executor.submit(task2);
        executor.shutdown();
    }
}
