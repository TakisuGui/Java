package F2_1;

public abstract class Shape {
    public abstract double calculateArea();
    public abstract double calculatePerimeter();

    public int comparePerimeter(Shape other) {
        if (other == null) {
            throw new IllegalArgumentException("比较对象不能为 null");
        }
        return compareDouble(this.calculatePerimeter(), other.calculatePerimeter());
    }

    /** 比较面积：1大于，0等于，-1小于 */
    public int compareArea(Shape other) {
        if (other == null) {
            throw new IllegalArgumentException("比较对象不能为 null");
        }
        return compareDouble(this.calculateArea(), other.calculateArea());
    }

    private static int compareDouble(double a, double b) {
        return Integer.compare(Double.compare(a, b), 0);
    }
}
