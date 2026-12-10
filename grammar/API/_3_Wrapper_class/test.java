package API._3_Wrapper_class;

import java.util.ArrayList;

public class test {
    static void main() {
        // Integer a1 = new Integer(12);
        Integer a2 = Integer.valueOf(12);
        System.out.println(a2);

        // 自动装箱：可以自动把基本类型的数据转换成对象。
        Integer a3 = 12;

        // 自动拆箱：可以自动把包装类型的对象转换成对应的基本数据类型。
        int a4 = a3;

        // 泛型和集合不支持基本数据类型，只能支持引用数据类型。
        // ArrayList<int> list = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(12); // 自动装箱
        list.add(13); // 自动装箱

        int rs = list.get(1); // 自动拆箱

        // 1、把基本类型的数据转换成字符串
        Integer a = 23;
        String rs1 = Integer.toString(a); // "23"
        System.out.println(rs1 + 1); // 231

        String rs2 = a.toString(); // "23"
        System.out.println(rs2 + 1);

        String rs3 = a + "";
        System.out.println(rs3 + 1);


        // 2、把字符串类型的数值转换成对应的基本类型。
        String ageStr = "29";
        int ageI = Integer.parseInt(ageStr); // 29
        int age2 = Integer.valueOf(ageStr);
        System.out.println(ageI + 1); // 30
        System.out.println(age2+2);

        String scoreStr = "99.5";
        double score = Double.parseDouble(scoreStr); // 99.5
        System.out.println(score + 0.5);
    }
}
