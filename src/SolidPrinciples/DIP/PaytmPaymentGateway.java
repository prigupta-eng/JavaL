package SolidPrinciples.DIP;

public class PaytmPaymentGateway implements  PaymentProcessor{
    @Override
    public void pay(double amount) {
        System.out.println("Paid via Paytm");
    }
}
