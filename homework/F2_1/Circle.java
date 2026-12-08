package F2_1;

public class Circle extends Shape {
    private double radius;

    public Circle() {
        this(0);
    }

    public Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("半径不能为负数: " + radius);
        }
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("圆形[半径=%.2f, 周长=%.2f, 面积=%.2f]",
                radius, calculatePerimeter(), calculateArea());
    }
}
