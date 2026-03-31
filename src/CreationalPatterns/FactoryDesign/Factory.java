package CreationalPatterns.FactoryDesign;

public class Factory {
   public Vehicle getInstance(String vehicle){
       return switch (vehicle.toLowerCase()){
           case "car"-> new Car();
           case "bike"-> new Bike();
           case "cycle"-> new Cycle();
           default -> throw new RuntimeException("Enter a valid vehicle");
       };
   }
}
