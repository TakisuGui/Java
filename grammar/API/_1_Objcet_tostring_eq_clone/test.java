package API._1_Objcet_tostring_eq_clone;

public class test {
    static void main() throws CloneNotSupportedException {
        Stu s1=new Stu("abc",23);
        System.out.println(s1);

        Stu s2=new Stu("abc",23);
        System.out.println(s1.equals(s2));
        // 默认比较地址


        Stu s3=(Stu) s1.clone();
        System.out.println(s3);

        user u1=new user(new double[]{1.1, 5.14});
        user u2=(user) u1.clone();
        System.out.println(u1.getScores());
        System.out.println(u2.getScores());
    }


}
