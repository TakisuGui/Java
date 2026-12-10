package Generics._3;

import java.util.ArrayList;

public interface Data<T> {
    void add(T t);
    ArrayList<T> get(String name);
}
