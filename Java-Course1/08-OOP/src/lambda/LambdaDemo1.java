package lambda;

/**
 * 认识Lambda表达式：搞清楚其基本作用
 */
public class LambdaDemo1 {
    public static void main(String[] args) {
        Animal cat = new Animal() {
            @Override
            public void cry() {
                System.out.println("cat cry");
            }
        };
        cat.cry();

        // 错误示范：Lambda并不是可以简化全部的匿名内部类，Lambda只能简化函数式接口的匿名内部类
        // Animal cat = () -> {System.out.println("cat cry");}

        Swim s1 = new Swim() {
            @Override
            public void swimming() {
                System.out.println("student swimming");
            }
        };
        s1.swimming();

        // Lambda只能简化函数式接口的匿名内部类
        Swim s2 = () -> {
            System.out.println("teacher swimming");
        };
        s2.swimming();
    }
}

abstract class Animal {
    public abstract void cry();
}

// 函数式接口：只有一个抽象方法的接口
@FunctionalInterface // 声明函数式接口的注解
interface Swim {
    void swimming();
}
