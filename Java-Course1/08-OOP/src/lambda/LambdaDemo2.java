package lambda;

import innerclass.Person;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.Comparator;

/**
 * Lambda表达式简化实际示例
 */
public class LambdaDemo2 {
    public static void main(String[] args) {
        test1();
        test2();
    }

    private static void test1() {
        Person[] people = new Person[6];
        people[0] = new Person("殷素素", 35, 171.5, '女');
        people[1] = new Person("杨幂", 28, 168.5, '女');
        people[2] = new Person("张无忌", 25, 181.5, '男');
        people[3] = new Person("小昭", 19, 165.5, '女');
        people[4] = new Person("赵敏", 27, 167.5, '女');
        people[5] = new Person("刘亦菲", 36, 168, '女');

        /*Arrays.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return o2.getAge() - o1.getAge();
            }
        });*/

        /*Arrays.sort(people, (Person o1, Person o2) -> {
            return o2.getAge() - o1.getAge();
        });*/

        // Lambda简化写法
        Arrays.sort(people, (o1, o2) -> o2.getAge() - o1.getAge());

        // 遍历数组中的对象并输出
        for (int i = 0; i < people.length; i++) {
            Person person = people[i];
            System.out.println(person);
        }
    }

    private static void test2() {
        JFrame window = new JFrame("登录窗口");
        window.setSize(300, 200);
        window.setLocationRelativeTo(null); // 居中显示
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JButton btn = new JButton("登录");
        /*btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("用户点击了登录按钮");
            }
        });*/
        /*btn.addActionListener((ActionEvent e) -> {
            System.out.println("用户点击了登录按钮");
        });*/
        // Lambda简化写法
        btn.addActionListener(e -> System.out.println("用户点击了登录按钮"));
        panel.add(btn);

        window.add(panel);
        window.setVisible(true);
    }
}
