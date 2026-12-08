package F1_3;

public class F1_3 {
    public static void main(String[] args) {
        Animal myPet = new Dog(); // 父类引用指向子类对象
        myPet.sound(); // 输出：Dog barks
        myPet.eat();   // 输出：Dog is eating
    }
}

abstract class Animal
{
    public abstract void sound();

    public void eat()
    {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal
{
    @Override
    public void sound()
    {
        System.out.println("Dog barks");
    }

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }
}

