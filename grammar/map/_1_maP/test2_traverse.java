package map._1_maP;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class test2_traverse {
    public static void main(String[] args) {
        // 准备一个Map集合。
        Map<String, Double> map = new HashMap<>();
        map.put("a", 162.5);
        map.put("a", 169.8); // 重复键，覆盖旧值
        map.put("b", 165.8);
        map.put("c", 169.5);
        map.put("d", 183.6);
        System.out.println(map);


        // 1、获取Map集合的全部键
        Set<String> keys = map.keySet();
        System.out.println(keys);

        // 2、遍历全部的键，根据键获取其对应的值
        for (String key : keys) {
            // 根据键获取对应的值
            double value = map.get(key);
            System.out.println(key + "=====>" + value);
        }

        // 调用Map集合提供entrySet方法，把Map集合转换成键值对类型的Set集合
        Set<Map.Entry<String, Double>> entries = map.entrySet();
        for (Map.Entry<String, Double> entry : entries) {
            String key = entry.getKey();
            double value = entry.getValue();
            System.out.println(key + "---->" + value);
        }

        map.forEach((k, v) -> {
            System.out.println(k + "--->" + v);
        });

        map.forEach(new BiConsumer<String, Double>() {
            @Override
            public void accept(String k, Double v) {
                System.out.println(k + "---->" + v);
            }
        });
    }
}
