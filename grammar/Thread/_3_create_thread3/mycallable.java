package Thread._3_create_thread3;

import java.util.concurrent.Callable;

public class mycallable implements Callable<String> {
    private int n;
    public mycallable(int n) {
        this.n = n;
    }

    // 重写call 方法
    @Override
    public String call() throws Exception {
        int sum=0;
        for(int i=1;i<=n;i++) sum+=i;
        return "求和为 "+sum;
    }
}
