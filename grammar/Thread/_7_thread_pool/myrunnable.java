package Thread._7_thread_pool;

public class myrunnable implements Runnable{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+"输出");

        try {
            Thread.currentThread().sleep(Integer.MAX_VALUE);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
