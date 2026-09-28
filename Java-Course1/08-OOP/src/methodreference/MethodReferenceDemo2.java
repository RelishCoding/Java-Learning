package methodreference;

import java.util.Arrays;

/**
 * 实例方法引用的使用场景
 * 语法：对象名::实例方法
 * 使用前提：Lambda表达式里只是通过对象名称调用一个实例方法，且“->”前后参数的形式一致，才可以使用实例方法引用
 */
public class MethodReferenceDemo2 {
    public static void main(String[] args) {
        Student[] students = new Student[6];
        students[0] = new Student("殷素素", 35, 171.5, '女');
        students[1] = new Student("杨幂", 28, 168.5, '女');
        students[2] = new Student("张无忌", 25, 181.5, '男');
        students[3] = new Student("小昭", 19, 165.5, '女');
        students[4] = new Student("赵敏", 27, 167.5, '女');
        students[5] = new Student("刘亦菲", 36, 168, '女');

        // 需求：按照身高升序排序
        Student student = new Student();
        // Arrays.sort(students, (o1, o2) -> student.compareByHeight(o1, o2));
        // 使用实例方法引用进行简化
        Arrays.sort(students, student::compareByHeight);

        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            System.out.println(s);
        }
    }
}
