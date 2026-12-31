package collection;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * 认识并发修改异常问题，搞清楚每种遍历的区别
 */
public class CollectionTraversalTest {
    public static void main(String[] args) {
        // 需求：删除全部枸杞
        ArrayList<String> list = new ArrayList<>();
        list.add("Java入门");
        list.add("宁夏枸杞");
        list.add("黑枸杞");
        list.add("人字拖");
        list.add("特级枸杞");
        list.add("枸杞子");
        list.add("西洋参");

        ArrayList<String> list2 = new ArrayList<>(list);
        ArrayList<String> list3 = new ArrayList<>(list);
        ArrayList<String> list4 = new ArrayList<>(list);
        ArrayList<String> list5 = new ArrayList<>(list);
        ArrayList<String> list6 = new ArrayList<>(list);

        for (int i = 0; i < list.size(); i++) {
            String name = list.get(i);
            if (name.contains("枸杞")) {
                list.remove(name);
            }
        }
        // 出现并发修改异常，没删干净
        System.out.println(list); // [Java入门, 黑枸杞, 人字拖, 枸杞子, 西洋参]

        System.out.println("-----------------");

        // 解决方案1：删除数据后做一步i--操作（前提是支持索引）
        for (int i = 0; i < list2.size(); i++) {
            String name = list2.get(i);
            if (name.contains("枸杞")) {
                list2.remove(name);
                i--;
            }
        }
        System.out.println(list2);

        System.out.println("------------------");

        // 解决方案2：倒着遍历并删除（前提是支持索引）
        for (int i = list3.size() - 1; i >= 0; i--) {
            String name = list3.get(i);
            if (name.contains("枸杞")) {
                list3.remove(name);
            }
        }
        System.out.println(list3);

        System.out.println("-----------------");

        // 迭代器遍历并删除默认也存在并发修改异常问题
        Iterator<String> iterator = list4.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            if (name.contains("枸杞")) {
                // list4.remove(name); // ConcurrentModificationException
                // 解决方案：使用迭代器自己的方法来删除
                iterator.remove();
            }
        }
        System.out.println(list4);

        System.out.println("---------------");

        // 用增强for和Lambda都没有办法解决并发修改异常问题
        // 结论：增强for和Lambda只适合做遍历，不适合做遍历并修改操作
        for (String s : list5) {
            if (s.contains("枸杞")) {
                list5.remove(s); // ConcurrentModificationException
            }
        }
        System.out.println(list5);

        list6.forEach(s -> {
            if (s.contains("枸杞")) {
                list6.remove(s); // ConcurrentModificationException
            }
        });
        System.out.println(list6);
    }
}
