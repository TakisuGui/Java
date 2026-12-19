package collection._3_set;

import collection.test2_hashset.stu;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class test3_treeset {
    static void main() {
        Set<Integer> set1=new TreeSet<>();
        set1.add(1);
        set1.add(-1);
        set1.add(5);
        set1.add(5);
        set1.add(4);
        System.out.println(set1);

        Set<stu> set2=new TreeSet<>();
        stu s1=new stu(20,160,"张三");
        stu s2=new stu(34,156,"李四");
        stu s3=new stu(34,156,"李四");
        stu s4=new stu(67,132,"王五");
        stu s5=new stu(67,56,"12");
        set2.add(s1);
        set2.add(s2);
        set2.add(s3);
        set2.add(s4);
        set2.add(s5);
        System.out.println(set2);

        // treeset 就近选择自带的比较器排序
        Set<stu> set3=new TreeSet<>(new Comparator<stu>() {
            @Override
            public int compare(stu o1, stu o2) {
                return Double.compare(o1.getHeight(),o2.getHeight());
            }
        });
        set3.add(s1);
        set3.add(s2);
        set3.add(s3);
        set3.add(s4);
        set3.add(s5);
        System.out.println(set3);
    }
}
