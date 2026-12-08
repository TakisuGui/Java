package F2_3;

public class AlipayPayment implements Payment {
    private String account;
    private double balance;

    public AlipayPayment(String account, double balance) {
        this.account = account;
        setBalance(balance);
    }

    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }
    public double getBalance() { return balance; }

    public void setBalance(double balance) {
        if (balance < 0) throw new IllegalArgumentException("余额不能为负数");
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.printf("[支付宝] 支付失败：金额无效 (%.2f)%n", amount);
            return false;
        }
        if (amount > balance) {
            System.out.printf("[支付宝] 支付失败：余额不足 (余额=%.2f, 需付=%.2f)%n",
                    balance, amount);
            return false;
        }
        balance -= amount;
        System.out.printf("[支付宝] 支付成功：账号=%s, 扣款=%.2f, 余额=%.2f%n",
                account, amount, balance);
        return true;
    }

    @Override
    public boolean refund(double amount) {
        if (amount <= 0) {
            System.out.printf("[支付宝] 退款失败：金额无效 (%.2f)%n", amount);
            return false;
        }
        balance += amount;
        System.out.printf("[支付宝] 退款成功：账号=%s, 退款=%.2f, 余额=%.2f%n",
                account, amount, balance);
        return true;
    }

    @Override
    public String toString() {
        return String.format("支付宝[账号=%s, 余额=%.2f]", account, balance);
    }
}
