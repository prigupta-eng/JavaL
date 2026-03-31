package SolidPrinciples.DIP;

public class DebitCardPaymentGateway implements PaymentProcessor{
    @Override
    public void pay(double amount) {
        System.out.println("Paid via Debit card");
    }
}
