package Inner;

public class Member_Inner_Class {
    public static void main(String[] args) {
        Outer.inner oi = new Outer().new inner();

        Outer o=new Outer();
        System.out.println(o.getinner());
    }
}




class Outer
{
    class inner
    {

    }

    public inner getinner()
    {
        return new inner();
    }
}