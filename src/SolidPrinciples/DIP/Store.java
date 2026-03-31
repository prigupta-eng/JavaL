package SolidPrinciples.DIP;

public class Store {
    PaymentProcessor paymentProcessor;
    Store(PaymentProcessor pp){
        this.paymentProcessor = pp;
    }
    public void purchase(double amount){
        paymentProcessor.pay(amount);
    }

    static void main() {
        PaymentProcessor myCard = new DebitCardPaymentGateway();
        Store store = new Store(myCard);
        store.purchase(400);
    }
}
