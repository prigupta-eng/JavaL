package MultithreadingPrac;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccWithLock {
    private final Lock lock = new ReentrantLock();
    private int balance = 5000;
    public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + "Attempting to withdraw");
        try {
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if(balance >= amount){
                    try{
                        System.out.println(Thread.currentThread().getName()+"Proceeding with withdrawl");
                        Thread.sleep(4000);
                        balance -= 50;
                        System.out.println(Thread.currentThread().getName() +"Transaction completed Current balance " + balance);
                    }
                    catch (InterruptedException e){
                        throw  new RuntimeException(e);
                    }
                    finally {
                        lock.unlock();
                    }

                }else{
                    System.out.println(Thread.currentThread().getName() + "Insufficient balance");
                }

            }
            else {
                System.out.println(Thread.currentThread().getName()+"Couldn't acquire the lock will try again");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
