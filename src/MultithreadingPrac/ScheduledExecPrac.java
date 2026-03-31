package MultithreadingPrac;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecPrac {
    static void main() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//        scheduler.schedule(()-> System.out.println("Hello"),5, TimeUnit.SECONDS);
        scheduler.scheduleAtFixedRate(()->{
            System.out.println("Task executed after every 3 seconds");
        },5,3, TimeUnit.SECONDS);


        scheduler.schedule(()->{
            System.out.println("Initiating shutdown");
            scheduler.shutdown();
        },20, TimeUnit.SECONDS);
    }
}
