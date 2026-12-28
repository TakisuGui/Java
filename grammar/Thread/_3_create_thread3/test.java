package Thread._3_create_thread3;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class test
{
    // 创建 callable 对象
    static void main() throws Exception {
        Callable<String> call=new mycallable(100);

        // 把Callable的对象封装成一个FutureTask对象（任务对象）

        // 未来任务对象的作用
        // 1、是一个任务对象，实现了Runnable对象.
        // 2、可以在线程执行完毕之后，用未来任务对象调用get方法获取线程执行完毕后的结果。
        FutureTask<String> f1=new FutureTask<>(call);
        new Thread(f1).start();

        Callable<String> call2=new mycallable(200);
        FutureTask<String> f2=new FutureTask<>(call2);
        new Thread(f2).start();

        // 等待上面线程执行1完毕才会执行
        String rs=f1.get();
        System.out.println(rs);
        System.out.println(f2.get());
    }
}
