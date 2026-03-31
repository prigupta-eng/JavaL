import Interfaces.PaymentProcessor;

public class CreditCardPaymentProcessorImpl implements PaymentProcessor {
    @Override
    public void pay(double money) {
        System.out.println("Processing payment of " + money + currency);
    }
}
