package F2_3;

public class PaymentTest {
    public static void main(String[] args) {

        // 场景1：支付宝余额充足
        System.out.println("--- 支付宝（余额充足） ---");
        Payment alipay = new AlipayPayment("138****1234", 500.0);
        ShoppingCart cart1 = new ShoppingCart();
        cart1.addItem(new Item("Java核心技术", 128.0, 1));
        cart1.addItem(new Item("机械键盘", 299.0, 1));
        cart1.setPayment(alipay);
        System.out.printf("总价: %.2f%n", cart1.calculateTotal());
        System.out.println("结算: " + (cart1.checkout() ? "成功" : "失败"));
        System.out.println(alipay);

        // 场景2：微信余额不足
        System.out.println("\n--- 微信（余额不足） ---");
        Payment wechat = new WechatPayment("wx_openid_abc123", 50.0);
        ShoppingCart cart2 = new ShoppingCart();
        cart2.addItem(new Item("显示器", 1299.0, 1));
        cart2.addItem(new Item("鼠标垫", 39.0, 2));
        cart2.setPayment(wechat);
        System.out.printf("总价: %.2f%n", cart2.calculateTotal());
        System.out.println("结算: " + (cart2.checkout() ? "成功" : "失败"));
        System.out.println(wechat);

        // 场景3：支付成功后退款
        System.out.println("\n--- 微信成功 + 退款 ---");
        Payment wechat2 = new WechatPayment("wx_openid_xyz789", 1000.0);
        ShoppingCart cart3 = new ShoppingCart();
        cart3.addItem(new Item("耳机", 199.0, 1));
        cart3.addItem(new Item("数据线", 29.0, 2));
        cart3.setPayment(wechat2);
        if (cart3.checkout()) {
            wechat2.refund(29.0);
            System.out.println(wechat2);
        }
    }
}
