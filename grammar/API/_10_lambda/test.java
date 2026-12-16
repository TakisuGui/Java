package API._10_lambda;

import java.util.Arrays;
import java.util.function.IntToDoubleFunction;

public class test {
    public static void main(String[] args) {

//        Animal a = new Animal(){
//            @Override
//            public void run() {
//                System.out.println("狗跑的贼快~~");
//            }
//        };
//        a.run();

        // 注意：Lambda表达式并不是说能简化全部匿名内部类的写法，只能简化函数式接口的匿名内部类。
        // 错误的代码！
//        Animal a = () -> {
//            System.out.println("狗跑的贼快~~");
//        };
//        a.run();

//        Swimming s = new Swimming() {
//            @Override
//            public void swim() {
//                System.out.println("学生快乐的游泳~~~");
//            }
//        };
//        s.swim();

        Swimming s = () -> {
            System.out.println("学生快乐的游泳~~~");
        };
        s.swim();

        double[] prices = {99.8, 128, 100};
        Arrays.setAll(prices,(int value)->
        {
            return prices[value]*0.8;
        });
        System.out.println(Arrays.toString(prices));

        Integer[] a = {991, 128, 100,114,6,-9};
        Arrays.sort(a,(Integer p,Integer q)->
        {
            return q-p;
        });
        System.out.println(Arrays.toString(a));


//        Lambda表达式的省略写法
//        参数类型可以省略不写。
//        如果只有一个参数，参数类型可以省略，同时()也可以省略。
//        如果Lambda表达式中的方法体代码只有一行代码，可以省略大括号不写，同时要省略分号！此时，如果这行代码是return语句，也必须去掉return不写。

        Arrays.sort(a,(p,q)->q-p);
        System.out.println(Arrays.toString(a));
    }

    interface Swimming {
    void swim();
    }

    abstract class Animal {
    public abstract void run();
    }

}
