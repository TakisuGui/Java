package Thread._5_thread_safe;

public class DrawThread extends Thread {
    private Account acc;


    public DrawThread(Account acc,String name) {
        this.acc = acc;
        super(name);
    }

    @Override
    public void run() {
    acc.drawMoney(100000);
    }
}
