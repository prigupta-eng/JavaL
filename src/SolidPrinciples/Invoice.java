package SolidPrinciples;

public class Invoice {
    private double amount;
    Invoice(double amount){
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
class InvoiceRepository{
    void save(Invoice invoice){
        System.out.println("saving data to database");
    }
}
