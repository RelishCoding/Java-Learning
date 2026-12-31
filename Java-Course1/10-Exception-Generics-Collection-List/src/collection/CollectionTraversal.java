package collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

/**
 * 掌握Collection的三种遍历方式
 */
public class CollectionTraversal {
    public static void main(String[] args) {
        Collection<String> list = new ArrayList<>();
        list.add("张无忌");
        list.add("赵敏");
        list.add("周芷若");
        list.add("小昭");

        // 遍历方式一：迭代器遍历
        // 得到这个集合的迭代器对象
        Iterator<String> iterator = list.iterator();
        // System.out.println(iterator.next());
        // System.out.println(iterator.next());
        // System.out.println(iterator.next());
        // System.out.println(iterator.next());
        // System.out.println(iterator.next()); // NoSuchElementException

        // 使用while循环来遍历
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println(name);
        }
        System.out.println("-----------------");

        // 遍历方式二：增强for循环
        for (String name : list) {
            System.out.println(name);
        }

        // 增强for也可以用来遍历数组
        String[] names =  {"张无忌", "赵敏", "周芷若", "小昭"};
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println("---------------");

        // 遍历方式三：Lambda表达式
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });

        // 简化写法
        list.forEach(s -> System.out.println(s));

        // 进一步简化
        list.forEach(System.out::println);
    }
}
