package Thread._5_thread_safe;

public class test {
    static void main() {
        Account acc=new Account("114514",100000);

        // 创建俩个线程
        new DrawThread(acc,"张三").start(); // 张三
        new DrawThread(acc,"李四").start(); // 李四


    }
}
