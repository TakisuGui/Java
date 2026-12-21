package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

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
    }
}
