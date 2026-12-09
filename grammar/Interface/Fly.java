package Interface;

public interface Fly
{
    // 1. 成员变量：默认是 public static final（常量），必须赋初始值
    String TYPE = "飞行物";

    // 2. 抽象方法：默认是 public abstract，不能有方法体
    void fly();

    // 3. 默认方法 (Java 8+)：可以有方法体，实现类不需要强制重写
    default void land() {
        System.out.println("默认降落方式：滑行降落");
    }

    // 4. 静态方法 (Java 8+)：属于接口本身，只能通过 接口名.方法名() 调用
    static void checkWeather() {
        System.out.println("天气良好，可以起飞");
    }
}
