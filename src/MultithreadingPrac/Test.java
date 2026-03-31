package MultithreadingPrac;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class Test {
    public static void main() {

//        World obj = new World();
//        Thread t1 = new Thread(obj);
//        t1.start();
//
//        for(; ;){
//            System.out.println("Hello");
//        }

//        Counter counter = new Counter();
//        MyThread1 t1 = new MyThread1(counter);
//        MyThread1 t2 = new MyThread1(counter);
//        t1.start();
//        t2.start();
//        try {
//            t1.join();
//            t2.join();
//        }catch (Exception e){
//            throw new RuntimeException(e);
//        }
//        System.out.println(counter.getCount());
        try(var exec = Executors.newVirtualThreadPerTaskExecutor()){
            IntStream.range(0,10_000).forEach(i->{
                exec.submit(()->{
                    System.out.println("VT");
                });
            });
        }
    }
}
