package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/**
 * 搞清楚Collection提供的通用集合功能
 */
public class CollectionDemo2 {
    public static void main(String[] args) {
        Collection<String> list = new ArrayList<>();

        // 添加元素
        list.add("张三");
        list.add("李四");
        list.add("王五");
        System.out.println(list); // [张三, 李四, 王五]

        // 获取集合的元素个数
        System.out.println(list.size()); // 3

        // 删除集合元素
        list.remove("李四");
        System.out.println(list); // [张三, 王五]

        // 判断集合是否为空
        System.out.println(list.isEmpty()); // false

        // 判断集合中是否存在某个数据
        System.out.println(list.contains("张三")); // true

        // 把集合转换成数组
        Object[] arr1 = list.toArray();
        System.out.println(Arrays.toString(arr1));

        // 把集合转换成字符串数组（拓展）
        String[] arr2 = list.toArray(String[]::new);
        System.out.println(Arrays.toString(arr2));

        // 清空集合
        list.clear();
        System.out.println(list); // []
    }
}
