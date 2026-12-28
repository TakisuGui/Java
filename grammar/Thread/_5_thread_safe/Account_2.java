package Thread._5_thread_safe;

public class Account_2 {
    private String cardId; // 卡号
    private double money; // 余额。
    public Account_2() {
    }
    public String getCardId() {
        return cardId;
    }
    public double getMoney() {
        return money;
    }
    public Account_2(String cardId, double money) {
        this.cardId = cardId;
        this.money = money;


    }
    public Account_2(String cardId) {
        this.cardId = cardId;
    }
    public Account_2(double money) {
        this.money = money;
    }



    public synchronized void drawMoney(double money) // 同步方法
    {
        String name= Thread.currentThread().getName();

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
