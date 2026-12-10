package Generics._4_generics_method;

public class _1
{
    static void main() {
        String rs=test("abc");
        System.out.println(rs);
    }

    public static <T> T test(T t)
    {
        return t;
    }
}

// 泛型上下限
// ? extends a    a及其子类
// ? super a      b及其父类

// 1 泛型是在工作编译阶段的，一旦程序编译成class文件，class文件中就不存在泛型了，泛型擦除。
// 2、泛型不支持基本数据类型，只能支持对象类型（引用数据类型）。
//    ArrayList<int> list1 = new ArrayList<>();
//    ArrayList<double> list2 = new ArrayList<>();
//    ArrayList<Integer> list1 = new ArrayList<>();
//        list1.add(12);
//
//    ArrayList<Double> list2 = new ArrayList<>();
//        list2.add(23.5);