
public class Cylinder extends Circle {

    private double height;

    public Cylinder() {
        this(1.0);
    }

    public Cylinder(double radius) {
        this(radius, 1, "red");
    }

    public Cylinder(double radius, double height) {
        this(radius, height, "red");
    }

    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double getArea() {
        return 2 * super.getArea() + 2 * Math.PI * super.getRadius() * height;
    }

    public double getVolume() {
        return super.getArea() * height;
    }

    @Override
    public String toString() {
        return "Cylinder: subclass of " + super.toString() + " height=" + height;
    }
}
