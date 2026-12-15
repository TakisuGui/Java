package API._4_String_Builder_StringJoiner;

import java.util.StringJoiner;

public class test {
    static void main() {
        StringBuilder s = new StringBuilder("itheima");

        // 1、拼接内容
        s.append(12);
        s.append("黑马");
        s.append(true);

        // 支持链式编程
        s.append(666).append("黑马2").append(666);

        System.out.println(s);

        // 2、反转操作
        s.reverse();
        System.out.println(s);

        // 3、返回字符串的长度
        System.out.println(s.length());

        // 4、把StringBuilder对象又转换成String类型。
        String rs = s.toString();
        System.out.println(rs);


        // StringBuilder效率高于String
        // StringBuffer的用法与StringBuilder是一模一样的
        // 但StringBuilder是线程不安全的 StringBuffer是线程安全的

        // StringJoiner s = new StringJoiner(", "); // 间隔符
        StringJoiner ss = new StringJoiner(", ", "[", "]"); // 间隔符
        ss.add("java1");
        ss.add("java2");
        ss.add("java3");
        System.out.println(ss); // [java1, java2, java3]
    }
}

