package CreationalPatterns.FactoryDesign;

public class FactoryTest {
    static void main() {
//        Factory factory = new Factory();
//        try {
//            Vehicle vehicle = factory.getInstance("car");
//            vehicle.drive();
//
//            vehicle = factory.getInstance("Bike");
//            vehicle.drive();
//
//            vehicle = factory.getInstance("cycle");
//            vehicle.drive();
//        }
//        catch (RuntimeException e){
//            System.out.println("Error "+ e);
//        }

        VehicleFactory vf = new CarFactory();
        vf.deliverVehicle();

        vf = new BikeFactory();
        vf.deliverVehicle();
    }
}
