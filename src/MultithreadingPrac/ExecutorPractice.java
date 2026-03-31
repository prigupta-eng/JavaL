package MultithreadingPrac;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorPractice {
    static void main() {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for(int i = 1; i <= 10; i++){

            int reportNum   = i;
            executor.execute(()->{
                String threadId = Thread.currentThread().getName();
                try {
                    System.out.println(threadId + "is starting the generation of pdf "+reportNum);

                    Thread.sleep(2000);
                    System.out.println(threadId + " FINISHED Report #" + reportNum);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        executor.shutdown();

    }
}
