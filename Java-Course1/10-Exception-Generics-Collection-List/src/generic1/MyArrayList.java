package generic1;

import java.util.ArrayList;

// 自定义泛型类
public class MyArrayList<E> {
    private ArrayList<E> list = new ArrayList<>();

    public boolean add(E e) {
        return list.add(e);
    }

    public boolean remove(E e) {
        return list.remove(e);
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
