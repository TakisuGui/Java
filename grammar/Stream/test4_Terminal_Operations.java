package Stream;

import API._9_arrays.sort.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class test4_Terminal_Operations {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        Student s1 = new Student("abc", 168.5, 25);
        Student s2 = new Student("abc", 168.5, 25);
        Student s3 = new Student("123", 145, 12);
        Student s4 = new Student("kfc", 25, 50);
        Student s5 = new Student("114", 514, 1919);
        Student s6 = new Student("zxc", 34, 168);
        Collections.addAll(students, s1, s2, s3, s4, s5, s6);

        // 计算出身高超过168的学生有几人。
        long size = students.stream().filter(s -> s.getHeight() > 168).count();
        System.out.println(size);

        // 找出身高最高的学生对象，并输出。
        Student s = students.stream().max((o1, o2) -> Double.compare(o1.getHeight(), o2.getHeight())).get();
        System.out.println(s);

        // 找出身高最矮的学生对象，并输出。
        Student ss = students.stream().min((o1, o2) -> Double.compare(o1.getHeight(), o2.getHeight())).get();
        System.out.println(ss);

        // 请找出身高超过170的学生对象，并放到一个新集合中去返回。
        List<Student> newList = students.stream()
                .filter(st -> st.getHeight() > 170)
                .collect(Collectors.toList());
        System.out.println(newList);

        // 请找出身高超过170的学生对象，并把学生对象的名字和身高，存入到一个Map集合返回。
        Map<String, Double> newMap = students.stream()
                .filter(st -> st.getHeight() > 170)
                .collect(Collectors.toMap(Student::getName, Student::getHeight));
        System.out.println(newMap);

    }

}
