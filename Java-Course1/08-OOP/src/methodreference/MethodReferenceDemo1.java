package methodreference;

import java.util.Arrays;

/**
 * 静态方法引用的使用场景
 * 语法：类名::静态方法
 * 使用前提：Lambda表达式里只是调用一个静态方法，且“->”前后参数的形式一致，才可以使用静态方法引用
 */
public class MethodReferenceDemo1 {
    public static void main(String[] args) {
        Student[] students = new Student[6];
        students[0] = new Student("殷素素", 35, 171.5, '女');
        students[1] = new Student("杨幂", 28, 168.5, '女');
        students[2] = new Student("张无忌", 25, 181.5, '男');
        students[3] = new Student("小昭", 19, 165.5, '女');
        students[4] = new Student("赵敏", 27, 167.5, '女');
        students[5] = new Student("刘亦菲", 36, 168, '女');

        // Arrays.sort(students, (o1, o2) -> o1.getAge() - o2.getAge());
        // Arrays.sort(students, (o1, o2) -> Student.compareByAge(o1, o2));
        // 使用静态方法引用进行简化
        Arrays.sort(students, Student::compareByAge);

        for (int i = 0; i < students.length; i++) {
            Student s = students[i];
            System.out.println(s);
        }
    }
}
