package collection._3_set;

import java.util.Set;
import java.util.TreeSet;

public class test1 {
    static void main() {
        // Set<Integer> set = new HashSet<>(); // 创建了一个HashSet的集合对象。 一行经典代码 HashSet: 无序不重复 无索引
        // Set<Integer> set = new LinkedHashSet<>(); // 有序 不重复 无索引
        Set<Integer> set = new TreeSet<>(); // 可排序（升序） 不重复 无索引
        set.add(666);
        set.add(555);
        set.add(555);
        set.add(888);
        set.add(888);
        set.add(777);
        set.add(777);
        System.out.println(set);
    }
}
