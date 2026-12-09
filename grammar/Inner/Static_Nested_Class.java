package Inner;

//注意事项：
//1.静态内部类也是成员内部类中的一种
//2.静态内部类只能访问外部类中的静态变量和静态方法，
//  如果想要访问非静态的需要创建外部类的对象。

//创建静态内部类对象的格式：
//      外部类名.内部类名 对象名 = new 外部类名.内部类名();
//调用静态方法的格式：
//      外部类名.内部类名.方法名();

//创建静态内部类的对象
//只要是静态的东西，都可以用类名点直接获取

public class Static_Nested_Class {
    static void main() {
        Outer2.inner p=new Outer2.inner();
        p.show1();
        p.show2();
        Outer2.inner.show2();
    }
}


class Outer2
{
    int a=10;
    static int b=20;

    static class inner
    {
        public void show1()
        {
            Outer2 p=new Outer2();
            System.out.println(p.a);
            System.out.println("11");
        }
        public static void show2()
        {
            System.out.println("22");
        }
    }
}