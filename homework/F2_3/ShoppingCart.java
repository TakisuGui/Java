package F2_3;

import java.util.ArrayList;
import java.util.List;

class ShoppingCart {
    private List<Item> items;
    private Payment payment;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Item item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public boolean checkout() {
        double total = calculateTotal();
        return payment.pay(total);
    }
}
