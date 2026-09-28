package methodreference;

import java.util.Arrays;
import java.util.Comparator;

/**
 * 特定类型的方法引用
 * 如果某个 Lambda 表达式里只是调用一个特定类型的实例方法，
 * 并且前面参数列表中的第一个参数是作为方法的主调，后面的所有参数都是作为该实例方法的入参，
 * 则此时就可以使用特定类型的方法引用
 */
public class MethodReferenceDemo3 {
    public static void main(String[] args) {
        // 需求：有一个字符串数组，里面是人名，请按照名字的首字母升序排序
        String[] names = {"Tom", "Jerry", "Bobi", "曹操" , "Mike", "angela",  "Dlei", "Jack", "Rose", "Andy", "caocao"};

        Arrays.sort(names); // 默认按照首字母的ASCII码升序排序

        // 要求：忽略首字母的大小进行升序排序
        // Java官方默认是搞不定的，需要我们自己指定比较规则
        Arrays.sort(names, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                // Java提供的按照首字母忽略大小写比较字符串的方法：compareToIgnoreCase
                return o1.compareToIgnoreCase(o2);
            }
        });
        // 使用Lambda表达式进行简化
        Arrays.sort(names, (String o1, String o2) -> o1.compareToIgnoreCase(o2));
        // 使用特定类型方法引用进行简化
        Arrays.sort(names, String::compareToIgnoreCase);

        System.out.println(Arrays.toString(names));
    }
}
