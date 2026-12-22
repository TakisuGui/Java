package map._2_hashmap;

import API._9_arrays.sort.Student;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class linkedhashmap {
    public static void main(String[] args) {
        // Map<String, Integer> map = new HashMap<>();   // 按照键 无序，不重复，无索引。
        Map<String, Integer> map = new LinkedHashMap<>(); // 按照键 有序，不重复，无索引。
        map.put("手表", 100);
        map.put("手表", 220);
        map.put("手机", 2);
        map.put("Java", 2);
        map.put(null, null);
        System.out.println(map);
    }
}
