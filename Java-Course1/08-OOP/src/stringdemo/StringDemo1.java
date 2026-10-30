package stringdemo;

import java.util.Scanner;

/**
 * 掌握创建字符串对象，封装要处理的字符串数据，调用String提供的方法处理字符串
 */
public class StringDemo1 {
    public static void main(String[] args) {
        // 1、推荐方式一：直接用""就可以创建字符串对象，封装字符串数据
        String s1 = "hello";
        System.out.println(s1);
        System.out.println(s1.length());

        // 2、方式二：通过构造器初始化对象
        String s2 = new String(); // 不推荐
        System.out.println(s2); // 空字符串

        String s3 = new String("hello"); // 不推荐
        System.out.println(s3);

        char[] chars = {'h', 'e', 'l', 'l', 'o'};
        String s4 = new String(chars);
        System.out.println(s4);

        byte[] bytes = {97, 98, 99, 65, 67, 68};
        String s5 = new String(bytes);
        System.out.println(s5); // abcACD

        System.out.println("-----------------");

        // 只有""给出的字符串对象放在字符串常量池，相同内容只放一个
        String s6 = "abc";
        String s7 = "abc";
        System.out.println(s6 == s7); // true

        String s8 = new String("abc");
        String s9 = new String("abc");
        System.out.println(s8 == s9); // false

        System.out.println("------------------");

        // 调用字符串的方法，处理字符串数据
        // 案例：简易版的登录
        String rightLoginName = "admin";
        System.out.println("请输入您的登录名：");
        Scanner sc = new Scanner(System.in);
        String loginName = sc.nextLine();
        // 字符串对象的内容比较，千万不要用==，==默认比较地址，字符串对象的内容一样时地址不一定一样
        // 比较字符串内容，建议用String提供的equals方法，只要内容一样就返回true，不关心地址
        /*if (loginName == rightLoginName) {
            System.out.println("恭喜您登录成功");
        } else {
            System.out.println("用户名错误登录失败");
        }*/
        if (rightLoginName.equals(loginName)) {
            System.out.println("恭喜您登录成功");
        } else {
            System.out.println("用户名错误登录失败");
        }

        System.out.println("------------------");

        System.out.println("请输入手机号登录：");
        String phone = sc.nextLine();
        System.out.println("系统显示以下手机号码进入：");
        String newPhone = phone.substring(0, 3) + "****" + phone.substring(7);
        System.out.println(newPhone);
    }
}
