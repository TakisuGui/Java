package Thread._1_Create_thread1;

// 1、让子类继承Thread线程类。

public class mythread extends Thread{
    // 2、必须重写Thread类的run方法
    @Override
    public void run() {
        // 描述线程的执行任务。
        for (int i = 1; i <= 5; i++) {
            System.out.println("MyThread线程输出：" + i);
        }
    }
}
