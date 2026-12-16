package API._11_method_references;

public class test3 {
    public static void main(String[] args) {
        // 创建这个接口的匿名内部类对象。
//        CreateCar cc = new CreateCar(){
//            @Override
//            public Car create(String name, double price) {
//                return new Car(name, price);
//            }
//        };

        // CreateCar cc = (name, price) -> new Car(name, price);

        // 构造器引用
        CreateCar cc = Car::new;
        Car c = cc.create("114", 49.9);
        System.out.println(c);
    }
}

interface CreateCar {
    Car create(String name, double price);
}

class Car {
    private String name;
    private double price;

    public Car() {
    }

    // 构造器引用 Car::new 对应的就是这个有参构造器
    public Car(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // 重写 toString 方便 System.out.println(c) 打印出内容而不是地址
    @Override
    public String toString() {
        return "Car{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
