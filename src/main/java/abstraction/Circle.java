package abstraction;

public class Circle extends Shape {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public String getDetails() {
        return getName() + " (Circle) - Area: " + area();
    }
}
