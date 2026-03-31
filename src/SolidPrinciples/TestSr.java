package SolidPrinciples;

public class TestSr {
    static void main() {
        Invoice invoice = new Invoice(500);
        InvoicePrinter ip = new InvoicePrinter();
        ip.printer(invoice);
    }
}
