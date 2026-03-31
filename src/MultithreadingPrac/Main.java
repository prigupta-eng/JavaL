package MultithreadingPrac;

public class Main {
    static void main() {
        BankAccount bankAccount = new BankAccount();
//        BankAccWithLock bankAccount = new BankAccWithLock();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                bankAccount.withdraw(50);
            }
        };

        Thread t1 = new Thread(task, "Thread1");
        Thread t2 = new Thread(task, "Thread2");
        t1.start();
        t2.start();
    }

}
