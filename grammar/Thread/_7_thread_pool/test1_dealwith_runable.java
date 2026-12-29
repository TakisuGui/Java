package Thread._7_thread_pool;

import java.util.concurrent.*;

public class test1_dealwith_runable {
    static void main() {
//        public ThreadPoolExecutor(int corePoolSize,
                        //        int maximumPoolSize,
                        //        long keepAliveTime,
                        //        TimeUnit unit,
                        //        BlockingQueue<Runnable> workQueue,
                        //        ThreadFactory threadFactory,
                        //        RejectedExecutionHandler handler)

//        参数一：corePoolSize：指定线程池的核心线程的数量。
//        参数二：maximumPoolSize：指定线程池的最大线程数量。
//        参数三：keepAliveTime：指定临时线程的存活时间。
//        参数四：unit：指定临时线程存活的时间单位(秒、分、时、天)
//        参数五：workQueue：指定线程池的任务队列。  线程池的任务队列（如 ThreadPoolExecutor 的 workQueue）只存放已提交但尚未开始执行的任务，正在执行的线程不在队列里。
//        参数六：threadFactory：指定线程池的线程工厂。
//        参数七：handler：指定线程池的任务拒绝策略（线程都在忙，任务队列也满了的时候，新任务来了该怎么处理）


            ExecutorService pool= new ThreadPoolExecutor(3,5,6,
                  TimeUnit.SECONDS,new ArrayBlockingQueue<>(4),Executors.defaultThreadFactory(),
                  new ThreadPoolExecutor.AbortPolicy());

            Runnable target =new myrunnable();
            pool.execute(target); // 会自动创建一个新线程 自动执行
            pool.execute(target);
            pool.execute(target);
            // 默认不死亡

            pool.execute(target); // 复用前面的核心线程
            pool.execute(target);
            pool.execute(target);
            pool.execute(target); // 线程任务队列满了

            pool.execute(target); // 任务队列满了 仍创建线程会创建临时线程
            pool.execute(target);


//            pool.execute(target); // 临时也满了 会拒绝



//
//  ThreadPoolExecutor.AbortPolicy             丢弃任务并抛出RejectedExecutionException异常。**是默认的策略**
//  ThreadPoolExecutor.DiscardPolicy           丢弃任务，但是不抛出异常 这是不推荐的做法
//  ThreadPoolExecutor.DiscardOldestPolicy     抛弃队列中等待最久的任务 然后把当前任务加入队列中
//  ThreadPoolExecutor.CallerRunsPolicy        由主线程负责调用任务的run()方法从而绕过线程池直接执行

            pool.shutdown(); // 所有任务执行完毕后关闭线程池
//            pool.shutdownNow(); // 立即马上关闭
    }
}
