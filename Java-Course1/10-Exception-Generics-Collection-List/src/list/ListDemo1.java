package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 掌握List系列集合独有的功能
 */
public class ListDemo1 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("张三");
        names.add("李四");
        names.add("王五");
        System.out.println(names); // [张三, 李四, 王五]

        // 在第三个位置插入数据
        names.add(2, "赵六");
        System.out.println(names); // [张三, 李四, 赵六, 王五]

        // 删除第二个数据
        System.out.println(names.remove(1)); // 根据下标删除，返回删除的数据
        System.out.println(names); // [张三, 赵六, 王五]

        // 修改第三个位置的数据
        names.set(2, "田七");
        System.out.println(names); // [张三, 赵六, 田七]

        // 获取第一个位置的数据
        System.out.println(names.get(0)); // 张三

        System.out.println("-----------四种遍历演示---------------");

        // 1、for循环
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }
        System.out.println("--------------");

        // 2、迭代器
        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);
        }
        System.out.println("--------------");

        // 3、增强for
        for (String name : names) {
            System.out.println(name);
        }
        System.out.println("--------------");

        // 4、lambda表达式
        names.forEach(System.out::println);
    }
}
