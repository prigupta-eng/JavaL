package BasicThreadPoolPrac;

import java.util.List;
import java.util.concurrent.*;

public class ExecutorServicePrac {
    static void main() {
        ExecutorService executor = Executors.newFixedThreadPool(2);

//        Future<Integer> future = executor.submit(()->{
//            Thread.sleep(2000);
//            return 100;
//        });
//
//        System.out.println("Waiting");
//        try {
//            System.out.println("result is : "+ future.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }
        List<Callable<Integer>> tasks = List.of(
                ()->{
                    System.out.println("Work started by : "+ Thread.currentThread().getName());
                    Thread.sleep(2000);
                    return 1;},
                ()->{
                    System.out.println("Work started by : "+ Thread.currentThread().getName());
                    Thread.sleep(2000);
                    return 2;},
                ()->{
                    System.out.println("Work started by : "+ Thread.currentThread().getName());
                    Thread.sleep(2000);
                    return 3;},
                ()->{
                    throw new RuntimeException("Error");
                }

        );
        List<Future<Integer>> future;
        try {
            future = executor.invokeAll(tasks);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        for (Future<Integer> f : future) {
            try {
                System.out.println(f.get());
            } catch (ExecutionException e) {
                System.out.println("Task failed: " + e.getCause());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
