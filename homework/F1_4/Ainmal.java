package F1_4;

abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public abstract void sound();

    public void eat() {
        System.out.println(name + " is eating");
    }
}
