package API._9_arrays.sort;

import java.util.Objects;

public class Student implements Comparable<Student> {
    private String name;
    private double height;
    private int age;


    public Student() {}

    public Student(String name, double height, int age) {
        this.name = name;
        this.height = height;
        this.age = age;
    }

    public Student(String 张三, double v) {
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public double getHeight() { return height; }

    public void setHeight(double height) { this.height = height; }

    public int getAge() { return age; }

    public void setAge(int age) { this.age = age; }



    @Override
    public int compareTo(Student o) {
        // 约定1：认为左边对象 大于 右边对象 请您返回正整数
        // 约定2：认为左边对象 小于 右边对象 请您返回负整数
        // 约定3：认为左边对象 等于 右边对象 请您一定返回0
        // 按照年龄升序排序。

//        if(this.age > o.age){
//            return 1;
//        }else if(this.age < o.age){
//            return -1;
//        }
//        return 0;

        return this.age-o.age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", height=" + height +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Double.compare(height, student.height) == 0 && age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, height, age);
    }

}
