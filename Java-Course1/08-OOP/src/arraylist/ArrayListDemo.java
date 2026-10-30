package arraylist;

import java.util.ArrayList;

/**
 * 掌握ArrayList集合的基本使用
 */
public class ArrayListDemo {
    public static void main(String[] args) {
        // 创建ArrayList对象，代表一个集合容器
        ArrayList<String> list = new ArrayList<>(); // 泛型定义集合
        // 添加数据
        list.add("赵敏");
        list.add("周芷若");
        list.add("小昭");
        System.out.println(list);

        // 查看数据
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));

        // 遍历集合。
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            System.out.println(s);
        }

        // 删除数据
        System.out.println(list.remove(2)); // 根据索引删除
        System.out.println(list);

        System.out.println(list.remove("赵敏")); // 根据元素删除
        System.out.println(list);

        // 修改数据
        list.set(0, "蛛儿");
        System.out.println(list);
    }
}
