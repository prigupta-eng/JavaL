package CreationalPatterns.FactoryDesign;

public class Car extends Vehicle{
    Car(){
        super();
        System.out.println("Car object created");
    }

    @Override
    public void drive() {
        System.out.println("Driving car");
    }
}
