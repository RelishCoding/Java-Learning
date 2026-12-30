package generic3;

import generic2.Student;

/**
 * 学会定义泛型方法，搞清楚作用
 */
public class GenericDemo4 {
    public static void main(String[] args) {
        String[] names = {"赵敏", "张无忌", "周芷若", "小昭"};
        printArray(names);
        System.out.println(getMax(names));

        Student[] students = new Student[5];
        printArray(students);
        System.out.println(getMax(students));
    }

    // 需求：打印任意数组的内容
    private static <T> void printArray(T[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

    private static <T> T getMax(T[] array) {
        return array[0];
    }
}
