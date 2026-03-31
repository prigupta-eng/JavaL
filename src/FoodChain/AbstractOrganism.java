package FoodChain;

public abstract class AbstractOrganism {
    private String name;

    public AbstractOrganism(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void performRole();
}
