package Thread._8_tz;

import java.util.concurrent.atomic.AtomicInteger;

public class myrunnable2 implements Runnable{

    // 整数修改用乐观锁,原子类实现
    private AtomicInteger count =new AtomicInteger();

    @Override
    public void run() {
        // 100次
        for (int i = 0; i < 100; i++) {
                System.out.println("count =======>" + (count.incrementAndGet()));
        }
    }
}
