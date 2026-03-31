package AbstractClasses;

public abstract class AbstractShape {
    String name;
    String color;
    int noOfSides;
    public abstract void getArea();

    public AbstractShape(String name, String color, int noOfSides) {
        this.name = name;
        this.color = color;
        this.noOfSides = noOfSides;
    }

    public AbstractShape() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
