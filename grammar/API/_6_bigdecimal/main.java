package API._6_bigdecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class main {
    public static void main(String[] args) {
        // 解决小数运算失真的问题
        double a=0.1; double b=0.2;
        double c = a+b;
        System.out.println(c);
        System.out.println("------------------------------------");

        // 把他们变成字符串封装成BigDecimal对象来运算。
        // BigDecimal a1 = new BigDecimal(Double.toString(a));
        // BigDecimal b1 = new BigDecimal(Double.toString(b));
        BigDecimal a1 = BigDecimal.valueOf(a);
        BigDecimal b1 = BigDecimal.valueOf(b);
        BigDecimal c1  = a1.add(b1);
        System.out.println(c1);

        BigDecimal i = BigDecimal.valueOf(0.1);
        BigDecimal j = BigDecimal.valueOf(0.3);
        BigDecimal k = i.divide(j, 2, RoundingMode.HALF_UP); // 除法
        System.out.println(k);

        // 把BigDecimal对象转换成double类型的数据
        double rs = k.doubleValue();
        System.out.println(rs);
    }
}
