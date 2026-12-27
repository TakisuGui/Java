package Thread._2_Create_thread2;

public class test1 {
    public static void main(String[] args) {
        // 3、创建任务对象。
        Runnable target = new runnable();
        // 4、把任务对象交给一个线程对象处理。
        // public Thread(Runnable target)
        new Thread(target).start();

        for (int i = 1; i <= 5; i++) {
            System.out.println("主线程main输出 ===》" + i);
        }
    }
}

// 优点：任务类只是实现接口，可以继续继承其他类、实现其他接口，扩展性强