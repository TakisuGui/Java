package collection._5_param;

import java.util.Arrays;

/**
 * 目标：认识可变参数，掌握其作用。
 */
public class test {
    public static void main(String[] args) {
        // 特点：
        test1();                          // 不传数据
        test1(10);                        // 传输一个数据给它
        test1(10, 20, 30);                // 传输多个数据给它
        test1(new int[]{10, 20, 30, 40}); // 传输一个数组给可变参数
    }

    // 一个形参列表只能有一个可变参数
    // 可变参数 必须放到形参列表最后
    public static void test1(int... nums) {
        // 可变参数在方法内部，本质就是一个数组。
        System.out.println(nums.length);
        System.out.println(Arrays.toString(nums));
        System.out.println("----------------------------------------");
    }
}
