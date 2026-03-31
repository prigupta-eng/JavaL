package SolidPrinciples.LSP;

public class SavingsAccount extends Account implements Withdrawable{

    @Override
    public void withdraw(double amount) {
        this.balance -= amount;
    }
}
