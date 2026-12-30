package generic1;

import java.util.ArrayList;

/**
 * 认识泛型，搞清楚使用泛型的好处
 */
public class GenericDemo1 {
    public static void main(String[] args) {
        ArrayList list1 = new ArrayList();
        list1.add("java");
        list1.add("php");
        list1.add(23);
        list1.add(99.9);
        list1.add(true);
        list1.add('a');
        list1.add(new Object());

        for (int i = 0; i < list1.size(); i++) {
            // 把数据进行类型转换
            String str = (String) list1.get(i); // 会出现ClassCastException
            System.out.println(str);
        }

        // ArrayList<String> list2 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<>(); // JDK 7开始支持后面类型可以不写
        list2.add("java");
        list2.add("php");
        // list2.add(30); // 报错

        for (int i = 0; i < list2.size(); i++) {
            String str = list2.get(i);
            System.out.println(str);
        }
    }
}
