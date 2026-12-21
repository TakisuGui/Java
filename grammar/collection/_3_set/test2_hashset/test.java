package collection._3_set.test2_hashset;

import java.util.HashSet;
import java.util.Set;

public class test {
    static void main() {
        Set<stu> a=new HashSet<>();
        stu s1=new stu(20,160,"张三");
        stu s2=new stu(34,156,"李四");
        stu s3=new stu(34,156,"李四");
        stu s4=new stu(67,132,"王五");

        a.add(s1); a.add(s2); a.add(s3); a.add(s4);
        System.out.println(a);
    }
}
