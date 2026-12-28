package Thread._4_thread_api;


public class test {

    public static void main(String[] args) {

        Thread t = new mythread("114线程");
        t.start();
        System.out.println(t.getName());

        Thread t2 = new mythread("514线程");
        t2.start();
        System.out.println(t2.getName());

        // 主线程的名字
        // Thread.currentThread() 获取当前线程的名字
        System.out.println(Thread.currentThread().getName());

        for (int i = 1; i <= 5; i++) {
            System.out.println("主线程main输出：" + i);
        }
    }
}


