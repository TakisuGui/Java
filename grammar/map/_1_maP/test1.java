package map._1_maP;

import java.util.*;

public class test1 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>(); // 一行经典代码。按照键无序，不重复，无索引。
        map.put("手表", 100);
        map.put("手表", 220);
        map.put("手机", 2);
        map.put("Java", 2);
        map.put(null, null);
        System.out.println(map);

        Map<Integer, String> map1 = new TreeMap<>(); // 可排序，不重复，无索引
        map1.put(23, "Java");
        map1.put(23, "MySQL");
        map1.put(19, "李四");
        map1.put(20, "王五");
        System.out.println(map1);

        // 2. public int size()：获取集合的大小
        System.out.println(map.size());

        // 3. public void clear()：清空集合
        // map.clear();
        // System.out.println(map);

        // 4. public boolean isEmpty()：判断集合是否为空，为空返回true，反之false
        System.out.println(map.isEmpty());

        // 5. public V get(Object key)：根据键获取对应值
        int v1 = map.get("手表");
        System.out.println(v1);
        System.out.println(map.get("手机")); // 2
        System.out.println(map.get("张三")); // null

        // 6. public V remove(Object key)：根据键删除整个元素(删除键会返回键的值)
        System.out.println(map.remove("手表"));
        System.out.println(map);

        // 7. public boolean containsKey(Object key)：判断是否包含某个键，包含返回true，反之false
        System.out.println(map.containsKey("手表")); // false
        System.out.println(map.containsKey("手机")); // true
        System.out.println(map.containsKey("java")); // false（区分大小写）
        System.out.println(map.containsKey("Java")); // true

        // 8. public boolean containsValue(Object value)：判断是否包含某个值。
        System.out.println(map.containsValue(2));    // true
        System.out.println(map.containsValue("2"));  // false（类型不同）

        // 9. public Set<K> keySet()：获取Map集合的全部键。
        Set<String> keys = map.keySet();
        System.out.println(keys);

        // 10. public Collection<V> values()：获取Map集合的全部值。
        Collection<Integer> values = map.values();
        System.out.println(values);

        // 11. 把其他Map集合的数据倒入到自己集合中来。（拓展）
        Map<String, Integer> map3 = new HashMap<>();
        map3.put("java1", 10);
        map3.put("java2", 20);
        Map<String, Integer> map2 = new HashMap<>();
        map2.put("java3", 10);
        map2.put("java2", 222);
        map3.putAll(map2); // putAll：把 map2 全部放入 map1
        System.out.println(map1);
    }
}
