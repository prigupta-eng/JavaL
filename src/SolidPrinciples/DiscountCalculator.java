package SolidPrinciples;

class StudentDiscount implements DiscountStrategy{
    @Override
    public double apply(double amount) {
        return amount*0.2;
    }
}
class VeteranDiscount implements DiscountStrategy{
    @Override
    public double apply(double amount) {
        return amount*0.5;
    }
}
public class DiscountCalculator {
    public double calculator(DiscountStrategy ds, double amount){
        return ds.apply(amount);
    }
    void main() {
        DiscountStrategy ds = new VeteranDiscount();
        DiscountCalculator dc = new DiscountCalculator();
        double amount = dc.calculator(ds, 2000);
        System.out.println("Amount after discount " + amount);
    }
}
