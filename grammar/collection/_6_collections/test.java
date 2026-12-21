package collection._6_collections;

import API._9_arrays.sort.Student;

import java.util.*;

public class test {
    public static void main(String[] args) {
        // 1. addAll：批量添加元素（本质是可变参数）
        // public static <T> boolean addAll(Collection<? super T> c, T... elements)
        List<String> names = new ArrayList<>();
        Collections.addAll(names, "张三", "王五", "李四", "张麻子");
        System.out.println(names);

        // 2. shuffle：打乱集合元素顺序
        // public static void shuffle(List<?> list)
        Collections.shuffle(names);
        System.out.println(names);

        // 3. sort：对 List 元素进行升序排序（元素需实现 Comparable）
        // public static <T> void sort(List<T> list)
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(5);
        list.add(2);
        Collections.sort(list);
        System.out.println(list); // [2, 3, 5]

        // 4. sort + Comparator：按自定义规则排序
        // public static <T> void sort(List<T> list, Comparator<? super T> c)
        List<Student> students = new ArrayList<>();
        students.add(new Student("张三", 170.5));
        students.add(new Student("李四", 165.0));
        students.add(new Student("王五", 180.2));

        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Double.compare(o1.getHeight(), o2.getHeight());
            }
        });
        System.out.println(students);
    }
}
