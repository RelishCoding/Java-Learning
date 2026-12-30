package generic1;

import java.util.ArrayList;

/**
 * 搞清楚泛型和集合不支持基本数据类型，只能支持对象类型（引用数据类型）
 */
public class GenericDemo6 {
    public static void main(String[] args) {
        // 泛型不支持基本数据类型
        // ArrayList<int> list = new ArrayList<>(); // error
        // 泛型擦除：泛型工作在编译阶段，等编译后泛型就没用了
        // 所以泛型在编译后都会被擦除，所有类型会恢复成Object类型

        // 解决方法：使用包装类
        // 把基本数据类型变成包装类对象
        // 手工包装
        // Integer i = new Integer(1); // 已过时
        Integer integer1 = Integer.valueOf(100); // 推荐写法
        Integer integer2 = Integer.valueOf(100);
        System.out.println(integer1 == integer2); // true，因为Integer类中已经缓存了-128~127

        // 自动装箱成对象：基本数据类型的数据可以直接变成包装对象的数据，不需要额外做任何事情
        Integer integer3 = 200;
        Integer integer4 = 200;
        System.out.println(integer3 == integer4); // false

        // 自动拆箱：把包装类型的对象直接给基本类型的数据
        int i1 = integer4;
        System.out.println(i1);

        ArrayList<Integer> list = new ArrayList<>();
        list.add(123); // 自动装箱
        int i2 = list.get(0);
        System.out.println(i2); // 自动拆箱

        System.out.println("------------------");

        // 包装类新增的功能：
        // 1、把基本类型的数据转换成字符串
        int i3 = 23;
        String s1 = Integer.toString(i3); // "23"
        System.out.println(s1 + 1); // 231

        Integer integer5 = i3;
        String s2 = integer5.toString(); // "23"
        System.out.println(s2 + 1); // 231

        String s3 = i3 + "";
        System.out.println(s3 + 1); // 231

        System.out.println("------------------");

        // 2、把字符串数值转换成对应的基本数据类型（很有用）
        String s4 = "98";
        // int i5 = Integer.parseInt(s4);
        int i5 = Integer.valueOf(s4);
        System.out.println(i5 + 1); // 99

        String s5 = "3.14";
        // double d = Double.parseDouble(s5);
        double d = Double.valueOf(s5);
        System.out.println(d + 2); // 5.14
    }
}
