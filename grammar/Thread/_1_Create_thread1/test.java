package Thread._1_Create_thread1;

public class test {
    // main方法是由一条默认的主线程负责执行。
    public static void main(String[] args) {
        // 3、创建MyThread线程类的对象代表一个线程
        Thread t = new mythread();
        // 4、启动线程（自动执行run方法的）
        t.start(); // main线程 t线程

        for (int i = 1; i <= 5; i++) {
            System.out.println("主线程main输出：" + i);
        }
    }
}


// 在 main 方法中：
// 先创建线程对象：Thread t = new MyThread();
// 再调用 t.start(); 启动新线程。
// 代码走到 t.start() 后，并不会等 MyThread 里的循环跑完，主线程会立刻继续往下执行 main 里的 for 循环。


//多线程的注意事项
//
//1、启动线程必须是调用start方法，不是调用run方法。  run只是普通对象顺序跑完
//2、不要把主线程任务放在启动子线程之前。