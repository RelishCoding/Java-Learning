package exception;

/**
 * 目标：认识自定义异常
 */
public class ExceptionDemo3 {
    public static void main(String[] args) {
        System.out.println("程序开始...");

        try {
            saveAge(300);
            System.out.println("方法调用成功");
        } catch (AgeIllegalException e) {
            e.printStackTrace();
            System.out.println("方法调用失败");
        }

        System.out.println("程序结束...");
    }

    // 需求：公司的系统收到的年龄只要小于1岁或者大于200岁，就是一个年龄非法异常
    private static void saveAge(int age) throws AgeIllegalException {
        if (age < 0 || age > 200) {
            // 年龄非法；抛出去一个异常
            throw new AgeIllegalException("年龄非法，age不能低于1岁，不能高于200岁");
        } else {
            System.out.println("年龄合法");
            System.out.println("保存年龄：" + age);
        }
    }
}
