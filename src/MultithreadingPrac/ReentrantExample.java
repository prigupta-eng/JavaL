package MultithreadingPrac;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
    Lock lock = new ReentrantLock();


    public  void outerMethod(){
        lock.lock();
        try {
            System.out.println("Outer method");
            innerMethod();
        }
        finally {
            lock.unlock();
        }
    }

    public void innerMethod(){
        lock.lock();
        try {
            System.out.println("Inner method");
        }
        finally {
            lock.unlock();
        }
    }

    static void main() {
        ReentrantExample exp = new ReentrantExample();
        exp.outerMethod();
    }
}
