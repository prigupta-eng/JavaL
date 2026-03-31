package WorkingWithStatic;
class  Mobile{
    private int id;
    private String brand;
    static String name ;

    static {
        System.out.println("Inside static block");
        name = "MobilePhone";
    }
    Mobile(int id, String brand){
        this.id = id;
        this.brand = brand;
    }
    public String getBrand() {
        return brand;
    }

    public int getId() {
        return id;
    }

    public  void show(){
        System.out.println("Mobile-id "+ id + " brand "+ brand +" name "+name);
    }
//    public static void show1(){
//        System.out.println("Mobile-id "+ id + " brand "+ brand +" name "+name);
//
//    }

}
public class Demo {
    public static void main(String[] args){
        Mobile obj = new Mobile(1,"samsoong");
        obj.show();
    }

}

