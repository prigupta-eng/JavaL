import FoodChain.AbstractOrganism;
import FoodChain.Frog;
import FoodChain.Grass;
import FoodChain.GrassHopper;

void main(){
    List<AbstractOrganism> foodChain = new ArrayList<>();
    Grass g = new Grass();
    GrassHopper gh = new GrassHopper();
    Frog f = new Frog();

    foodChain.add(g);
    foodChain.add(gh);
    foodChain.add(f);

    for(AbstractOrganism  o : foodChain){
        o.performRole();

        if(o instanceof Frog){
            Frog hunter = (Frog) o;
            hunter.catchPrey(gh);
        }
    }

}