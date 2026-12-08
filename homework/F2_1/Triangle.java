package F2_1;

public class Triangle extends Shape {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle() {
        this(0, 0, 0);
    }

    public Triangle(double sideA, double sideB, double sideC) {
        setSides(sideA, sideB, sideC);
    }

    public double getSideA() { return sideA; }
    public double getSideB() { return sideB; }
    public double getSideC() { return sideC; }

    public void setSideA(double sideA) { setSides(sideA, this.sideB, this.sideC); }
    public void setSideB(double sideB) { setSides(this.sideA, sideB, this.sideC); }
    public void setSideC(double sideC) { setSides(this.sideA, this.sideB, sideC); }

    public void setSides(double a, double b, double c) {
        if (a < 0 || b < 0 || c < 0) {
            throw new IllegalArgumentException("边长不能为负数");
        }
        if (!(a == 0 && b == 0 && c == 0)) {
            if (a + b <= c || a + c <= b || b + c <= a) {
                throw new IllegalArgumentException(
                        String.format("三边 %.2f, %.2f, %.2f 无法构成三角形", a, b, c));
            }
        }
        this.sideA = a;
        this.sideB = b;
        this.sideC = c;
    }

    @Override
    public double calculateArea() {
        // 海伦公式
        double s = calculatePerimeter() / 2.0;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public String toString() {
        return String.format("三角形[边a=%.2f, 边b=%.2f, 边c=%.2f, 周长=%.2f, 面积=%.2f]",
                sideA, sideB, sideC, calculatePerimeter(), calculateArea());
    }
}
