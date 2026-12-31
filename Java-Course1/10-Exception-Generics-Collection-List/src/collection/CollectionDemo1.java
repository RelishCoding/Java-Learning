package collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 搞清楚Collection集合的整体特点
 */
public class CollectionDemo1 {
    public static void main(String[] args) {
        // 1、List家族的集合：有序、可重复、有索引
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");
        System.out.println(list); // 打印顺序和添加顺序一致
        String str = list.get(3);
        System.out.println(str);

        // 2、Set家族的集合：无序、不可重复、无索引
        Set<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");
        System.out.println(set); // 打印顺序和添加顺序不一定一致
    }
}
