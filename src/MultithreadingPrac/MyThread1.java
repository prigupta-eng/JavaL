package MultithreadingPrac;

public class MyThread1 extends Thread{
    private Counter counter;

    MyThread1(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for(int i = 0; i < 10000; i++){
            counter.increment();
        }
    }
}
