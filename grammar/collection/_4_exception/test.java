package collection._4_exception;

import java.util.*;

public class test {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");
        list.add("李小龙");
        list.add("赵六");


        // 需求：找出集合中全部带"李"的名字，并从集合中删除。
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String name = it.next();
            if (name.contains("李")) {
                // list.remove(name); // 并发修改异常的错误。
                it.remove(); // 删除迭代器当前遍历到的数据，每删除一个数据后，相当于也在底层做了i--
            }
        }

        System.out.println("删除后: " + list);
    }
}
