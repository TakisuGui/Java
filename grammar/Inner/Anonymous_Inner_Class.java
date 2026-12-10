package Inner;

/*
匿名内部类的定义格式：
    new 类名/接口名(){
        重写类/接口里面的方法；
    }
匿名内部类的定义格式 = 没有名字的java类 + 继承/实现 + 重写方法 + 创建对象
最终格式可以理解为：是一个没有名字的java类的对象

没有名字的java类：大括号
Swim：就是这个没有名字的java类实现了Swim接口
重写方法：我们要在大括号当中重写Swim所有的抽象方法
创建对象：new关键字作用的是后面这个合格没有名字的java类，创建了他的对象

整体：创建了一个Swim实现类的对象，只不过这个类没有名字而已
 */
public class Anonymous_Inner_Class {
    static void main() {
        stu S=new stu();
        S.swim();
        goswim(S);

        goswim(new Swim()
        {
            @Override
            public void swim()
            {
                System.out.println(514);
            }
        });

        Swim ss=new Swim()
        {
            @Override
            public void swim()
            {
                System.out.println(114514);
            }
        };
        ss.swim();
    }


    public static void goswim(Swim s)
    {
        s.swim();
    }

}


interface Swim
{
    abstract void swim();
}

class stu implements Swim
{
    @Override
    public void swim()
    {
        System.out.println(114);
    }
}