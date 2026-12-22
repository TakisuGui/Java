package Stream;

import API._9_arrays.sort.Student;

import java.util.*;
import java.util.stream.Stream;

public class test3_Intermediate_Operations {
    public static void main(String[] args) {
        List<Double> scores = new ArrayList<>();
        Collections.addAll(scores, 88.5, 100.0, 60.0, 99.0, 9.5, 99.6, 25.0);

        // 需求1：找出成绩大于等于60分的数据，并升序后，再输出。
        scores.stream().filter(s -> s >= 60).sorted().forEach(s -> System.out.println(s));

        List<Student> students = new ArrayList<>();
        Student s1 = new Student( "abc",  168.5, 25);
        Student s2 = new Student(  "abc", 168.5, 25);
        Student s3 = new Student( "123",145,12);
        Student s4 = new Student("kfc", 25, 50);
        Student s5 = new Student( "114",514,1919);
        Student s6 = new Student("zxc", 34, 168);
        Collections.addAll(students, s1, s2, s3, s4, s5, s6);

        // 需求2：找出年龄大于等于23，且年龄小于等于30岁的学生，并按照年龄降序输出。
        students.stream()
                .filter(s -> s.getAge() >= 23 && s.getAge() <= 30)
                .sorted((o1, o2) -> o2.getAge() - o1.getAge())
                .forEach(System.out::println);

        // 需求3：取出身高最高的前3名学生，并输出。
        students.stream()
                .sorted((o1, o2) -> Double.compare(o2.getHeight(), o1.getHeight()))
                .limit(3)
                .forEach(System.out::println);

        // 需求4：取出身高倒数的2名学生，并输出。
        students.stream()
                .sorted((o1, o2) -> Double.compare(o2.getHeight(), o1.getHeight()))
                .skip(students.size() - 2) // 或者先升序再 limit(2)
                .forEach(System.out::println);

        // 需求5：找出身高超过168的学生叫什么名字，要求去除重复的名字，再输出。
        students.stream()
                .filter(s -> s.getHeight() > 168)
                .map(Student::getName)
                .distinct()
                .forEach(System.out::println);
        // distinct去重复，自定义类型的对象（希望内容一样就认为重复，重写hashCode,equals


        Stream<String> st1 = Stream.of("张三", "李四");
        Stream<String> st2 = Stream.of("张三2", "李四2", "王五");
        Stream<String> allSt = Stream.concat(st1, st2);
        allSt.forEach(System.out::println);
    }
}
