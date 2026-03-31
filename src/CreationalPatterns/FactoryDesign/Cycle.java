package CreationalPatterns.FactoryDesign;

public class Cycle extends Vehicle{
    Cycle(){
        super();
        System.out.println("Cycle object created");
    }

    @Override
    public void drive() {
        System.out.println("Riding a cycle");
    }
}
