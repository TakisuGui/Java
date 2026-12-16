package API._9_arrays.sort;

import java.util.Arrays;

public class test {
    public static void main(String[] args) {
        // 目标：掌握如何对数组中的对象进行排序。
        Student[] students = new Student[4];
        students[0] = new Student("1", 169.5, 23);
        students[1] = new Student("2", 163.8, 26);
        students[2] = new Student("2", 163.8, 26);
        students[3] = new Student("3", 167.5, 24);

        // 1. public static void sort(类型[] arr): 对数组进行排序。
        Arrays.sort(students);
        System.out.println(Arrays.toString(students));
    }
}
