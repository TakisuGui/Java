package Interface;

public class test {
    public static void main(String[] args) {
        // 接口不能直接 new，必须 new 它的实现类（多态）
        Fly bird = new bird();

        // 1. 调用抽象方法（看右边，执行子类逻辑）
        bird.fly();

        // 2. 调用默认方法（看右边，执行接口默认逻辑或子类重写逻辑）
        bird.land();

        // 3. 调用静态方法（只能通过接口名调用）
        Fly.checkWeather();

        // 4. 调用常量
        System.out.println(Fly.TYPE);


        bird p=new bird();
        p.fly();
        p.land();
    }
}
