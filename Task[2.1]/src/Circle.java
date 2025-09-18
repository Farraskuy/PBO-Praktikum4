
public class Circle extends Shape {

    private double radius;
    // private String color;

    public Circle() {
        this(1);
    }

    public Circle(double radius) {
        this(radius, "red");
    }

    // public Circle(double radius, String color) {
    //     this.radius = radius;
    //     this.color = color;
    // }

    public Circle(double radius, String color) {
        this(radius, "red", true);
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    // public String getColor() {
    //     return color;
    // }
    // public void setColor(String color) {
    //     this.color = color;
    // }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    // @Override
    // public String toString() {
    //     return "Circle[radius=" + radius + ",color=" + color + "]";
    // }
    
    @Override
    public String toString() {
        return "Circle[" + super.toString() + ",radius=" + radius + "]";
    }
}
