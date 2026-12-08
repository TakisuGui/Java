package F2_3;

public class WechatPayment implements Payment {
    private String openId;
    private double balance;

    public WechatPayment(String openId, double balance) {
        this.openId = openId;
        setBalance(balance);
    }

    public String getOpenId() { return openId; }
    public void setOpenId(String openId) { this.openId = openId; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        if (balance < 0) throw new IllegalArgumentException("余额不能为负数");
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.printf("[微信] 支付失败：金额无效 (%.2f)%n", amount);
            return false;
        }
        if (amount > balance) {
            System.out.printf("[微信] 支付失败：零钱不足 (余额=%.2f, 需付=%.2f)%n",
                    balance, amount);
            return false;
        }
        balance -= amount;
        System.out.printf("[微信] 支付成功：OpenID=%s, 扣款=%.2f, 余额=%.2f%n",
                openId, amount, balance);
        return true;
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= 0) {
            System.out.printf("[微信] 退款失败：金额无效 (%.2f)%n", amount);
            return false;
        }
        balance += amount;
        System.out.printf("[微信] 退款成功：OpenID=%s, 退款=%.2f, 余额=%.2f%n",
                openId, amount, balance);
        return true;
    }

    @Override
    public String toString() {
        return String.format("微信[OpenID=%s, 零钱=%.2f]", openId, balance);
    }
}
