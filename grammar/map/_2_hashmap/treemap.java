package map._2_hashmap;

import API._9_arrays.sort.Student;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class treemap {
    public static void main(String[] args) {
        Map<Student, String> map = new TreeMap<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Double.compare(o2.getHeight(), o1.getHeight());
            }
        });

        // 如果类作为key 必须重写了类的equals和hashcode
        map.put(new Student( "abc",  168.5, 25), "x");
        map.put(new Student(  "abc", 168.5, 25), "x");
        map.put(new Student( "123",145,12), "y");
        map.put(new Student( "114",514,1919), "z");


        System.out.println(map);
    }
}
