package FoodChain;

public class Grass extends AbstractOrganism implements  Prey{
    public Grass(){
        super("green grass");
    }

    @Override
    public void performRole() {
        System.out.println("grass is doing photosynthesis");
    }

    @Override
    public void beEaten() {
        System.out.println("grass is nibbled away");
    }
}
