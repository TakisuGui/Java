package Generics._1;

import java.util.ArrayList;

public class _1 {
    static void main() {
        // 编译的时候强制约束类型 避免强转异常
        ArrayList<String> list1=new ArrayList<String>();
        list1.add("abc");
        list1.add("xyz");
        list1.add("123");

        for(int i=0;i<list1.size();i++)
        {
            System.out.println(list1.get(i));
        }
    }
}
