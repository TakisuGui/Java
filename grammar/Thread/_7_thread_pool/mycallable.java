package Thread._7_thread_pool;

import java.util.concurrent.Callable;

public class mycallable implements Callable<String> {
    private int n;

    public mycallable(int n) {
        this.n = n;
    }

    @Override
    public String call() throws Exception {
        int sum=0;
        for(int i=1;i<=n;i++) sum+=i;
        return  Thread.currentThread().getName()+"输出"+" 求和为 "+sum;
    }
}
