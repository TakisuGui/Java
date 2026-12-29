package Thread._8_tz;

public class myrunnable implements Runnable{
    private int count; // 记录浏览人次

    @Override
    public void run() {
        // 100次
        for (int i = 0; i < 100; i++) {
            synchronized (this){
                System.out.println("count =======>" + (++count));
            }
        }
    }
}
