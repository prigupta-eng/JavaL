import AbstractClasses.AbstractVehicle;

public class Car extends AbstractVehicle {

    public Car(String brand, int year){
        super(brand, year);
    }
    @Override
    public void startEngine() {
        System.out.println("The " + getBrand() + "starts with a key turn");
    }
}

