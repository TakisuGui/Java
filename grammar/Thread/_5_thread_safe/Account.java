package Thread._5_thread_safe;

public class Account {
    private String cardId; // 卡号
    private double money; // 余额。
    public Account() {
    }
    public String getCardId() {
        return cardId;
    }
    public double getMoney() {
        return money;
    }
    public Account(String cardId, double money) {
        this.cardId = cardId;
        this.money = money;


    }
    public Account(String cardId) {
        this.cardId = cardId;
    }
    public Account(double money) {
        this.money = money;
    }



    public void drawMoney(double money)
    {
        String name= Thread.currentThread().getName();
        // 加入同步代码块
        synchronized (this) /* 声明同步锁 */ {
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
    }

    static void test11() {
        synchronized (Account.class)  // 静态拿该绑定的类
        {

        }
    }
}
