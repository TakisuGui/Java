package Thread._5_thread_safe;

public class test {
    static void main() {
        Account acc=new Account("114514",100000);

        // 创建俩个线程
        new DrawThread(acc,"张三").start(); // 张三
        new DrawThread(acc,"李四").start(); // 李四

        Account acc2=new Account("1919",100000);
        new DrawThread(acc2,"王五").start();
        new DrawThread(acc2,"赵六").start();

        // 但是因为全部人员共享还可以锁住 其他不是一个账户的提款人
        // 用this 避免冲突占用
        // 使用共享资源
    }
}
