package SolidPrinciples.LSP;

public abstract class Account {
    protected double balance;
    Account(){
        this.balance = 0;
    }
    void deposit(double amount){
        this.balance = amount;
    }

    public double getBalance() {
        return balance;
    }
}
