package API._11_method_references;

import API._9_arrays.sort.Student;

import java.util.Arrays;

public class test {
    public static void main() {
        Student[] students = new Student[4];
        students[0] = new Student("1", 169.5, 23);
        students[1] = new Student("2", 163.8, 26);
        students[2] = new Student("2", 163.8, 26);
        students[3] = new Student("3", 167.5, 24);

        // 静态方法应用
//        Arrays.sort(students,(o1,o2)->Comparebydata.comparedate(o1,o2));
        Arrays.sort(students,Comparebydata::comparedate);
        System.out.println(Arrays.toString(students));

        // 实例方法引用
        Comparebydata compare = new Comparebydata();
        // Arrays.sort(students, (o1, o2) -> compare.compareByAgeDesc(o1, o2)); // 降序
        Arrays.sort(students, compare::comparebydata); // 降序
        System.out.println(Arrays.toString(students));


    }




    public static class Comparebydata
    {
        public static int comparedate(Student o1,Student o2)
        {
            return o1.getAge()-o2.getAge();
        }

        public int comparebydata(Student o1,Student o2)
        {
            return o1.getAge()-o2.getAge();
        }

    }
}
