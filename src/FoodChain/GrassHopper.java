package FoodChain;

public class GrassHopper extends AbstractOrganism implements Prey{
    public GrassHopper(){
        super("Mantis");
    }

    @Override
    public void performRole() {
        System.out.println("GrassHopper is jumping");
    }

    @Override
    public void beEaten() {
        System.out.println("Grasshopper was caught mid-air");
    }
}
