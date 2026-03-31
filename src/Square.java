import AbstractClasses.AbstractShape;

public class Square extends AbstractShape {
    private static final int NO_OF_SIDES = 4;

    @Override
    public void getArea() {

    }

    public Square(String name, String color) {
        super(name, color, NO_OF_SIDES);
    }
}
