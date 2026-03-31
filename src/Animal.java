public class Animal {

    private String name;
    private int age;


    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void setName(String name){
        this.name = name;
    }
    public void eat(){
        System.out.println("Munch");
    }
    public void  createNoise(){
        System.out.println("MMMMMMMMMMmmmmm");
    }
}
