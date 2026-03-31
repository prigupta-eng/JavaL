package BasicThreadPoolPrac;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class SimpleThreadPool {
    private final BlockingQueue<Runnable> taskQueue;
    private final List<Worker> workers;

    public SimpleThreadPool(int numThreads) {
        taskQueue = new LinkedBlockingQueue<>();
        workers = new ArrayList<>();

        for(int i = 0; i < numThreads; i++){
            Worker worker = new Worker();
            workers.add(worker);
            worker.start();
        }
    }
    public void submit(Runnable task){
        taskQueue.offer(task);
    }

    private class Worker extends Thread{
        public void run(){
            while(true){
                try{
                    Runnable task = taskQueue.take();
                    task.run();
                }
                catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    static void main() {
        SimpleThreadPool stp = new SimpleThreadPool(3);
        for(int i = 0; i < 5; i++){
            int taskId = i;
            stp.submit(()->{
                System.out.println(taskId +" is performed by "+ Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                }
                catch (Exception e){
                    throw  new RuntimeException(e);
                }
            });
        }

    }
}
