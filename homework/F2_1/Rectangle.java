package F2_1;

public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle() {
        this(0, 0);
    }

    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    public double getLength() { return length; }

    public void setLength(double length) {
        if (length < 0) {
            throw new IllegalArgumentException("长度不能为负数: " + length);
        }
        this.length = length;
    }

    public double getWidth() { return width; }

    public void setWidth(double width) {
        if (width < 0) {
            throw new IllegalArgumentException("宽度不能为负数: " + width);
        }
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    @Override
    public String toString() {
        return String.format("矩形[长=%.2f, 宽=%.2f, 周长=%.2f, 面积=%.2f]",
                length, width, calculatePerimeter(), calculateArea());
    }
}
