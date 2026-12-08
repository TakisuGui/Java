package F1_4;

class Cat extends Animal implements Pet
{
    public Cat(String name) {
        super(name);
    }

    @Override
    public void sound() {
        System.out.println("Cat meows");
    }

    @Override
    public void play() {
        System.out.println(name + " is playing");
    }

    @Override
    public String getName() {
        return name;
    }
}
