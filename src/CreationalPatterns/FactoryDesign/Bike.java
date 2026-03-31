package CreationalPatterns.FactoryDesign;

public class Bike extends Vehicle{
    Bike(){
        super();
        System.out.println("Bike object created");
    }

    @Override
    public void drive() {
        System.out.println("Riding a bike");
    }
}
