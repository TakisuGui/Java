package API._12_regex_;

import java.util.Arrays;

public class test3 {
    public static void main(String[] args) {
        // 1、public String replaceAll(String regex , String newStr): 按照正则表达式匹配的内容进行替换
        // 把 张三ai8888李四aa5566王五fbbfsfs42425六七，中间的非中文字符替换成 "-"
        String s1 = "张三ai8888李四999aa5566王五fbbfsfs42425六七";
        System.out.println(s1.replaceAll("\\w+", "-"));

        // "我我我喜欢编编编编编编编编编编编程程程程！"，优化成"我喜欢编程！"。
        String s2 = "我我我喜欢编编编编编编编编编编编程程程程";
        /**
         * (.)一组：.匹配任意字符的。
         * \\1 :为这个组声明一个组号：1号
         * +: 声明必须是重复的字
         * $1可以去到第1组代表的那个重复的字
         */
        System.out.println(s2.replaceAll("(.)\\1+", "$1"));

        // 2、public String[] split(String regex): 按照正则表达式匹配的内容进行分割字符串，反回一个字符串数组。
        // 需求1：把 张三ai8888李四aa5566王五fbbfsfs42425六七，中的人名获取出来。
        String s3 = "张三ai8888李四999aa5566王五fbbfsfs42425六七";
        String[] names = s3.split("\\w+");
        System.out.println(Arrays.toString(names));
    }
}
