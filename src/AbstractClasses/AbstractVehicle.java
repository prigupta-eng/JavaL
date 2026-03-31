package AbstractClasses;

public abstract class AbstractVehicle {
    private String brand;
    private int year;;

    public AbstractVehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }

    public int getYear() {
        return year;
    }
    public String getBrand() {
        return brand;
    }
    public void setYear(int year){
        this.year = year;
    }
    public  void setBrand(String brand){
        this.brand = brand;
    }

    public abstract void startEngine();
    public void displayInfo(){
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}
