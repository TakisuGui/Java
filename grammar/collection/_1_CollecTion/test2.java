package collection._1_CollecTion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

public class test2 {
    public static void main(String[] args) {
        Collection<String> c = new ArrayList<>();
        c.add("赵敏");
        c.add("小昭");
        c.add("素素");
        c.add("灭绝");
        System.out.println(c);
        // c = [赵敏, 小昭, 素素, 灭绝]

//        boolean hasNext()	询问当前位置是否有元素存在，存在返回 true，不存在返回 false
//        E next()	获取当前位置的元素，并同时将迭代器对象移向下一个位置

        // 使用迭代器遍历集合
        // 1、从集合对象中获取迭代器对象。
        Iterator<String> it = c.iterator();
        // Iterator<E> iterator()	返回集合中的迭代器对象，该迭代器对象默认指向当前集合的第一个元素

        // 直接连续调用 next() 超出元素个数会报 NoSuchElementException
        // System.out.println(it.next());
        // System.out.println(it.next());
        // System.out.println(it.next());
        // System.out.println(it.next());
        // System.out.println(it.next()); // 出现异常的

        while (it.hasNext()) {
            System.out.println(it.next());
        }


        for (String ele : c) {
            System.out.println(ele);
        }


        // 1. 匿名内部类写法
        c.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        // 2. Lambda 表达式（带参数类型）
        c.forEach((String s) -> {
            System.out.println(s);
        });
        // 3. Lambda 表达式（省略参数类型）
        c.forEach(s -> {
            System.out.println(s);
        });
        // 4. Lambda 表达式（单行代码省略大括号）
        c.forEach(s -> System.out.println(s));
        // 5. 方法引用（最终极简写法，补充）
        c.forEach(System.out::println);
    }
}
