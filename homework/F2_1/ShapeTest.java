package F2_1;

public class ShapeTest {
    private static String cmpText(int result) {
        if (result > 0) return "大于";
        if (result < 0) return "小于";
        return "等于";
    }

    public static void main(String[] args) {
        System.out.println("========== 实验1：图形类层次结构 ==========\n");

        // 多态：父类引用指向子类对象
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        Shape triangle = new Triangle(3.0, 4.0, 5.0);
        Shape[] shapes = {circle, rectangle, triangle};

        System.out.println("--- 1. 多态调用 ---");
        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.printf("  面积=%.4f, 周长=%.4f%n",
                    shape.calculateArea(), shape.calculatePerimeter());
        }

        System.out.println("\n--- 2. 比较周长 ---");
        System.out.printf("圆 vs 矩形: %d (%s)%n",
                circle.comparePerimeter(rectangle),
                cmpText(circle.comparePerimeter(rectangle)));
        System.out.printf("圆 vs 三角形: %d (%s)%n",
                circle.comparePerimeter(triangle),
                cmpText(circle.comparePerimeter(triangle)));
        System.out.printf("矩形 vs 三角形: %d (%s)%n",
                rectangle.comparePerimeter(triangle),
                cmpText(rectangle.comparePerimeter(triangle)));

        System.out.println("\n--- 3. 比较面积 ---");
        System.out.printf("圆 vs 矩形: %d (%s)%n",
                circle.compareArea(rectangle),
                cmpText(circle.compareArea(rectangle)));
        System.out.printf("圆 vs 三角形: %d (%s)%n",
                circle.compareArea(triangle),
                cmpText(circle.compareArea(triangle)));
        System.out.printf("矩形 vs 三角形: %d (%s)%n",
                rectangle.compareArea(triangle),
                cmpText(rectangle.compareArea(triangle)));

        System.out.println("\n--- 4. getter/setter ---");
        Circle c = new Circle(2.0);
        c.setRadius(3.5);
        System.out.println(c + ", getRadius()=" + c.getRadius());

        System.out.println("\n--- 5. 异常处理 ---");
        try {
            new Circle(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("捕获: " + e.getMessage());
        }
        try {
            new Triangle(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("捕获: " + e.getMessage());
        }
    }
}
