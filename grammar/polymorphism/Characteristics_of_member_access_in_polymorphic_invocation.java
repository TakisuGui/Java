package polymorphism;

public class Characteristics_of_member_access_in_polymorphic_invocation {
    public static void main(String[] args) {
        /*
        变量调用 编译看左边 运行看左边
        方法调用 编译看左边 运行看右边
         */

        F1 p=new F2();
        System.out.println(p.name);
        // 调用成员变量：编译看左边，运行也看左边
        //   编译看左边：在把java文件编译成class文件的时候
        //   看父类当中有没有这个变量，如果有编译成功，如果没有报错
        //   运行也看左边：在代码真正运行的时候，使用父类当中的变量

        p.show();
        // 调用成员方法：编译看左边，运行看右边
        // 编译看左边：看父类当中有没有这个方法，如果没有代码报错
        // 运行看右边：在代码真正运行的时候，运行的时子类里面的方法
        // 如果子类没有重写 还是看父类

        // 弊端: 不能调用子类特有的方法
        // 把对象转回子类
        if(p instanceof F1)
        {
            F2 z=(F2) p;
            z.uni();
        }
    }
}


class F1 {
    String name = "11";

    public F1() {
    }
    public F1(String name) {
        this.name = name;
    }

    void show()
    {
        System.out.println(name);
    }
}

class F2 extends F1
{
    String name = "22";

    @Override
    void show() {
        System.out.println(name);
    }

    void uni()
    {
        System.out.println("Uni");
    }
}
