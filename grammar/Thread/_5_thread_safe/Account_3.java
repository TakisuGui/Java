package Thread._5_thread_safe;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Account_3 {
    private String cardId; // 卡号
    private double money; // 余额。
    public Account_3() {
    }
    public String getCardId() {
        return cardId;
    }
    public double getMoney() {
        return money;
    }
    public Account_3(String cardId, double money) {
        this.cardId = cardId;
        this.money = money;


    }
    public Account_3(String cardId) {
        this.cardId = cardId;
    }
    public Account_3(double money) {
        this.money = money;
    }

    private final Lock lk=new ReentrantLock(); // 每个账户的锁对象

    public void drawMoney(double money) // 同步方法
    {
        String name= Thread.currentThread().getName();
        lk.lock();

        try
        {
            if(this.money-money>=0){
                System.out.println(name + "取钱" + money + "成功");
                this.money-=money;
                System.out.println(name+"操作后"+"剩余" + this.money);
            }
            else
            {
                System.out.println("余额不足");
            }

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        finally {
            lk.unlock(); // 确保释放
        }
        // 手动加锁解锁

    }
}
