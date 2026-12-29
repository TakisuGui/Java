package Thread._7_thread_pool;

import java.util.concurrent.*;

public class test2_dealwith_callable {
    static void main() throws Exception {
        ExecutorService pool= new ThreadPoolExecutor(3,5,6,
                TimeUnit.SECONDS,new ArrayBlockingQueue<>(4), Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());

        Future<String> F1= pool.submit(new mycallable(100));
        Future<String> F2= pool.submit(new mycallable(200));
        Future<String> F3= pool.submit(new mycallable(300));
        Future<String> F4= pool.submit(new mycallable(400));

        System.out.println(F1.get());
        System.out.println(F2.get());
        System.out.println(F3.get());
        System.out.println(F4.get());
    }
}
