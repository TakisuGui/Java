package Inner;

/*
局部内部类
1.将内部类定义在方法里面就叫做局部内部类，类似于方法里面的局部变量。
2.外界是无法直接使用局部内部类，需要在方法内部创建对象并使用。
3.该类可以直接访问外部类的成员，也可以访问方法内的局部变量。
*/

public class Local_Inner_Class {
    static void main() {
        Outer3 p2=new Outer3();
        p2.show();
    }
}

class Outer3
{
    int b=20;

    public void show()
    {
        int a=10;

        class inner
        {
            String name="114514";
            public void method1()
            {
                System.out.println(a);
                System.out.println(name);
            }
            public static void method2()
            {
                System.out.println(2);
            }
        }

        inner i=new inner();
        System.out.println(i.name);
        inner.method2();
        i.method1();
    }
}
