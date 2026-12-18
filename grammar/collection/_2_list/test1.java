package collection._2_list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class test1 {
    public static void main(String[] args) {
        // 1.创建一个ArrayList集合对象（有序、可重复、有索引）
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        System.out.println(list);

        // 2.public void add(int index, E element): 在某个索引位置插入元素。
        list.add(2, "e");
        System.out.println(list);

        // 3.public E remove(int index): 根据索引删除元素,返回被删除元素
        System.out.println(list.remove(2));
        System.out.println(list);

        // 4.public E get(int index): 返回集合中指定位置的元素。
        System.out.println(list.get(3));

        // 5.public E set(int index, E element): 修改索引位置处的元素,修改成功后，会返回原来的数据
        System.out.println(list.set(3, "h"));
        System.out.println(list);

        // 遍历
        // (1) for循环
        for (int i = 0; i < list.size(); i++) {
            // i = 0 1 2
            String s = list.get(i);
            System.out.println(s);
        }
        // (2) 迭代器。
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        // (3) 增强for循环 (foreach遍历)
        for (String s : list) {
            System.out.println(s);
        }
        // (4) JDK 1.8 开始之后的Lambda表达式
        list.forEach(s -> {
            System.out.println(s);
        });
    }
}



