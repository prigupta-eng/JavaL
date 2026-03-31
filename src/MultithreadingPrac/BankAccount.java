package MultithreadingPrac;

public class BankAccount {
    private int balance = 5000;

    public synchronized void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + "Attempting to withdraw");
        if(balance >= amount){
            System.out.println(Thread.currentThread().getName()+"Procedding with withdrawl");
            try {
                Thread.currentThread().sleep(5000);
            }
            catch (Exception e){
                throw new RuntimeException(e);
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName()+"Completed withdrawl, Remaining balance "+ balance);
        }else {
            System.out.println("Insufficient balance");
        }
    }
}
