package Generics._2;

class Myarraylist<T> {
    private Object[] arr = new Object[10];
    private int size;

    public boolean add(T a) {
        arr[size++] = a;
        return true;
    }

    public T get(int intdex) {
        return (T) arr[intdex];
    }
}
