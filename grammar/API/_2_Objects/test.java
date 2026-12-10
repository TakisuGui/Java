package API._2_Objects;

import java.util.Objects;

public class test {
    static void main() {
        String s1="abc";
        String s2="abc";

        System.out.println(Objects.equals(s1,s2));  // 即使s1是null 也不会报错
    }

}
