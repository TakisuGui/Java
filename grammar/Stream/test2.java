package Stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class test2 {
    public static void main(String[] args) {
        // 1、获取List集合的Stream流
        List<String> names = new ArrayList<>();
        Collections.addAll(names, "A", "B", "C", "D", "E");
        Stream<String> stream = names.stream();

        // 2、获取Set集合的Stream流
        Set<String> set = new HashSet<>();
        Collections.addAll(set, "A德", "B", "C", "D", "E");
        Stream<String> stream1 = set.stream();
        stream1.filter(s -> s.contains("德")).forEach(s -> System.out.println(s));

        // 3、获取Map集合的Stream流
        Map<String, Double> map = new HashMap<>();
        map.put("A", 172.3);
        map.put("B巴", 168.3);
        map.put("C", 166.3);
        map.put("D巴", 168.3);

        Set<String> keys = map.keySet();
        Stream<String> ks = keys.stream();

        Collection<Double> values = map.values();
        Stream<Double> vs = values.stream();

        Set<Map.Entry<String, Double>> entries = map.entrySet();
        Stream<Map.Entry<String, Double>> kvs = entries.stream();
        kvs.filter(e -> e.getKey().contains("巴"))
                .forEach(e -> System.out.println(e.getKey() + "--->" + e.getValue()));

        // 4、获取数组的Stream流
        String[] names2 = {"A", "B", "C", "D"};
        Stream<String> s1 = Arrays.stream(names2);
        Stream<String> s2 = Stream.of(names2);
    }
}
