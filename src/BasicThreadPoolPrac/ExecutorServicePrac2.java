package BasicThreadPoolPrac;

import java.util.List;
import java.util.concurrent.*;

public class ExecutorServicePrac2 {
    static void main() {

        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Callable<Integer>> tasks = List.of(
                () -> {
                    Thread.sleep(1000);
                    return 1;
                },
                () -> {
                    Thread.sleep(3000); // slow
                    return 2;
                },
                () -> {
                    throw new RuntimeException("Fail");
                }
        );

        List<Future<Integer>> futures = null;
        try {
            futures = executor.invokeAll(tasks, 2, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        for (Future<Integer> f : futures) {
            try {
                if (f.isCancelled()) {
                    System.out.println("Task cancelled");
                } else {
                    System.out.println("Result: " + f.get());
                }
            } catch (ExecutionException | InterruptedException e) {
                System.out.println("Task failed: " + e.getCause());
            }
        }

        executor.shutdown();
    }
}
