package MultithreadingPrac;

public class MyThread extends Thread{

    @Override
    public void run() {
        for(int i = 0;i < 50; i++){
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(i);
        }
    }

    static void main() {
        MyThread t1 = new MyThread();
        t1.setDaemon(true);
        t1.start();
//        try {
//            t1.join();
//        }catch (InterruptedException e){
//            throw new RuntimeException(e);
//        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Hello");

    }
}
