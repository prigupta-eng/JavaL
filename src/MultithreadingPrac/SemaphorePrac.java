package MultithreadingPrac;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphorePrac {
    private final Semaphore semaphore;

    public SemaphorePrac(int permits){
        semaphore = new Semaphore(permits);
    }
    public void useResource(){
        try{
            semaphore.acquire();
            System.out.println("Resource is used by : "+Thread.currentThread().getName());
//            Thread.sleep(Duration.of(1, ChronoUnit.MINUTES));
            Thread.sleep(2000);
            System.out.println("Resource is released by : "+ Thread.currentThread().getName());
        }
        catch (Exception e){
            e.printStackTrace();
        }finally {
            semaphore.release();
        }
    }
    static void main() {
        SemaphorePrac obj = new SemaphorePrac(3);
        for (int i = 0; i < 10;i++){
            new Thread(() -> obj.useResource(),"Thread"+i).start();
        }
    }
}
