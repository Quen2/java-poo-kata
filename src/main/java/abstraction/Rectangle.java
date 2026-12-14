package abstraction;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }
    public String getDetails() {
        return getName() + " (Rectangle) - Area: " + area();
    }
}
