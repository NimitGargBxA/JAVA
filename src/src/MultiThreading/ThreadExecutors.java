package MultiThreading;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ThreadExecutors {
     static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService ex = Executors.newFixedThreadPool(5);
        Runnable runnable = () -> System.out.println("Hello");
        ex.submit(runnable);
        ex.execute(runnable);

        Callable<String> task = () -> "name";
        Future<String> future = ex.submit(task);
        System.out.println(future.get());

        Future<List<Integer>> evenNumbers = ex.submit(() -> {
            List<Integer> newList = new ArrayList<>();
            for(int i = 0; i <= 10; i+=2){
                newList.add(i);
            }
            return newList;
        });

        Future<List<Integer>> oddNumbers = ex.submit(() -> {
            List<Integer> newList = new ArrayList<>();
            for(int i = 1; i <= 10; i+=2){
                newList.add(i);
            }
            return newList;
        });

        System.out.println(evenNumbers.get());
        System.out.println(oddNumbers.get());
        ex.shutdown();
//
         ThreadPoolExecutor tpx = new ThreadPoolExecutor(5, 8, 10,
                 TimeUnit.SECONDS, new LinkedBlockingQueue<>());

         try (tpx) {
            tpx.submit(() -> {
                for (int i = 0; i <= 20; i++) {
                    System.out.println(i + " printed by " + Thread.currentThread().getName());
                }
            });

            tpx.shutdown();
         } catch (Exception e){
            System.out.println(e.getMessage());
         }
    }
}
