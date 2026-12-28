package Thread._4_thread_api;



public class mythread extends Thread{
    public mythread(String name) {
        super(name);
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName()+"线程输出：" + i);
        }
    }
}
