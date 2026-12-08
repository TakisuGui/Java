package F2_3;

public class Item {
    private String name;
    private double unitPrice;
    private int quantity;

    public Item(String name, double unitPrice, int quantity) {
        this.name = name;
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getUnitPrice() { return unitPrice; }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) throw new IllegalArgumentException("单价不能为负数");
        this.unitPrice = unitPrice;
    }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("数量不能为负数");
        this.quantity = quantity;
    }

    /** 单品总价 = 单价 × 数量 */
    public double getTotalPrice() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("商品[名称=%s, 单价=%.2f, 数量=%d, 小计=%.2f]",
                name, unitPrice, quantity, getTotalPrice());
    }
}