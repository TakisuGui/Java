package collection._2_list;

import java.util.LinkedList;

//ArrayList 是数组，LinkedList 是双向链表

public class linkedlist {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        // 1. 在列表开头/末尾添加元素
        list.addFirst("B"); // 开头插入 B
        list.addLast("C");  // 末尾追加 C
        list.addFirst("A"); // 开头插入 A
        list.addLast("D");  // 末尾追加 D
        System.out.println("添加后: " + list); // [A, B, C, D]

        // 2. 获取第一个和最后一个元素
        System.out.println("第一个元素: " + list.getFirst()); // A
        System.out.println("最后一个元素: " + list.getLast());  // D

        // 3. 删除并返回第一个和最后一个元素
        System.out.println("删除第一个: " + list.removeFirst()); // A
        System.out.println("删除最后一个: " + list.removeLast()); // D
        System.out.println("删除后: " + list); // [B, C]
    }
}
