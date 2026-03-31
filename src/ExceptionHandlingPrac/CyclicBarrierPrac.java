package ExceptionHandlingPrac;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierPrac {

    static void main() {
        int numberOfSubSystems = 4;
        CyclicBarrier barrier = new CyclicBarrier(numberOfSubSystems, ()->{
            System.out.println("All subsystems are up and running");
        });
        Thread server = new Thread(new Subsystems("Server", 2000, barrier));
        Thread database = new Thread(new Subsystems("Database", 3000, barrier));
        Thread cache = new Thread(new Subsystems("Cache", 3000, barrier));
        Thread messageService = new Thread(new Subsystems("MessageService", 1000, barrier));

        server.start();
        database.start();
        cache.start();
        messageService.start();

    }
}
class Subsystems implements Runnable{
    private final String name;
    private final int initializationTime;
    private final CyclicBarrier barrier;

    Subsystems(String name, int initializationTime, CyclicBarrier barrier){
        this.name = name;
        this.initializationTime = initializationTime;
        this.barrier = barrier;
    }
    @Override
    public void run(){
        try {
            System.out.println(name + " Initialization started");
            Thread.sleep(initializationTime);
            barrier.await();

            System.out.println(name + " Initialization completed");
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }



}