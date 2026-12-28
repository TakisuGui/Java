package Thread._4_thread_api;

public class test2_sleep_join {
    static void main() throws Exception {
        for(int i=1;i<=5;i++)
        {
            System.out.println(i);
            if(i==3) Thread.currentThread().sleep(3000);
        }

        // join 让当前线程先执行完
        Thread t1=new mythread("1");
        t1.start(); t1.join();
        Thread t2=new mythread("2");
        t2.start(); t2.join ();
    }
}
