
public class Rectangle extends Shape {

    private double width;
    private double length;

    public Rectangle() {
        this(1, 1, "red", true);
    }

    public Rectangle(double width, double length) {
        this(width, length, "red", true);
    }

    public Rectangle(double width, double length, String color) {
        this(width, length, color, true);
    }

    public Rectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getPerimeter() {
        return 2 * this.length + 2 * this.width;
    }

    @Override
    public String toString() {
        return "Rectangle[" + super.toString() + ",width=" + width + ",length=" + length + "]";
    }
}
