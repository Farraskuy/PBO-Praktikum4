
public class Square extends Rectangle {

    public Square() {
        this(1, "red", true);
    }

    public Square(double side) {
        this(side, "red", true);
    }

    public Square(double side, String color, boolean filled) {
    }

    public void setSide(double side) {
        super.setLength(side);
        super.setWidth(side);
    }

    public double getSide() {
        return super.getLength();
    }

    @Override
    public String toString() {
        return "Square[" + super.toString() + "]";
    }
}
