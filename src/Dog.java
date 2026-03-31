public class Dog extends Animal{
    @Override
    public void eat(){
        System.out.println("Chop chop");
    }

    @Override
    public void createNoise() {
        System.out.println("bark");;

    }
}
