package MultithreadingPrac;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountdownLatchPrac {
    static void main() {
        CountDownLatch latch = new CountDownLatch(3);

        Runnable task = () -> {
            System.out.println("Task started by Thread : "+ Thread.currentThread().getName());

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            latch.countDown();
        };
        ExecutorService executor = Executors.newFixedThreadPool(2);
        for(int i = 0;i < 3; i++){
            int taskId = i;
            executor.submit(task);
        }
//        new Thread(task).start();
//        new Thread(task).start();
//        new Thread(task).start();
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("All task finished");
        executor.shutdown();
    }

}
