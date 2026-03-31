import AbstractClasses.AbstractVehicle;
import Interfaces.Electric;

public class Tesla extends AbstractVehicle implements Electric {
    public Tesla(String model, int year) {
        super(model, year);
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand()+"Starts with a button push");
    }

    @Override
    public void chargeBattery() {
        System.out.println("Charging battery");
    }
}
