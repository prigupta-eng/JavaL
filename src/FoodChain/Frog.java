package FoodChain;

public class Frog extends AbstractOrganism{
    public Frog(){
        super("BullFrog");
    }

    @Override
    public void performRole() {
        System.out.println("Frog is sitting");
    }
    public void  catchPrey(Prey target){
        System.out.print(getName() + " sticks out its tongue... ");
        target.beEaten();
    }
}
