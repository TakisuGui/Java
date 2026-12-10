package Generics._2_generics_class;

public class _2 {
    static void main() {
        Myarraylist<String> List=new Myarraylist();
        List.add("aaa");
        List.add("bbb");
        String have=List.get(1);
        System.out.println(have);
    }
}

