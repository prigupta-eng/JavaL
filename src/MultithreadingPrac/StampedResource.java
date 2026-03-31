package MultithreadingPrac;

import java.util.concurrent.locks.StampedLock;

public class StampedResource {
    private int counter = 0;
    public StampedLock sLock;

    public StampedResource(StampedLock lock){
        this.sLock = lock;
    }
    public void increment(){
        long stamp = sLock.writeLock();
        try{
            counter++;
            System.out.println("Counter incremented by : "+ Thread.currentThread().getName());
        }
        finally {
            sLock.unlockWrite(stamp);
        }
    }
    public int getCounter(){
        long stamp = sLock.tryOptimisticRead();
        int value = counter;
        if(!sLock.validate(stamp)){
            stamp = sLock.readLock();
            try{
                value = counter;
            }
            finally {
                sLock.unlockRead(stamp);
            }
        }
        return value;
    }

    static void main() {
        StampedLock lock = new StampedLock();
        StampedResource resource = new StampedResource(lock);

        Thread writer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                resource.increment();
//                System.out.println("Writer: counter incremented");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Writer thread");

        Thread reader = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Reader: counter = " + resource.getCounter());
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        writer.start();
        reader.start();

        try {
            writer.join();
            reader.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final counter value: " + resource.getCounter());
    }

}


