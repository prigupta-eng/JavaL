package ExceptionHandlingPrac;
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}
public class Atm {
    static int balance = 5000;

    static void withdraw(int amount) throws InsufficientBalanceException{
        if(amount <= 0){
            throw new IllegalArgumentException("Invalid Amount");
        }
        if(amount > balance){
            throw  new InsufficientBalanceException("Not sufficient balance");
        }

        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }
    public static void main(String[] args) {
        try {
            withdraw(6000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }

}
