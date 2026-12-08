package F1_1;

public class F1_1 {
    public static void main(String[] args) {
        Person p1 = new Person(); // 使用无参构造
        Person p2 = new Person("Alice", 25); // 使用带参构造
        p1.introduce(); // 输出：Hi, I'm Unknown, 0 years old.
        p2.introduce(); // 输出：Hi, I'm Alice, 25 years old.
    }
}


class Person
{
    private String name;
    private int age;

    public Person()
    {
        this.name="Unknown";
        this.age=0;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void introduce() {
        System.out.println("Hi, I'm " + name + ", " + age + " years old.");
    }
}
