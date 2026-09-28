package methodreference;

/**
 * 理解构造器引用
 * 语法：类名::new
 * 若某个Lambda表达式里只是在创建对象，并且“→”前后参数情况一致，就可以使用构造器引用
 */
public class MethodReferenceDemo4 {
    public static void main(String[] args) {
        // 创建接口的匿名内部类对象
        /*CarFactory carFactory = new CarFactory() {
            @Override
            public Car getCar(String name) {
                return new Car(name);
            }
        };*/
        // 使用Lambda表达式进行简化
        // CarFactory carFactory = name -> new Car(name);
        // 使用构造器引用进行简化
        CarFactory carFactory = Car::new;

        Car car = carFactory.getCar("奔驰");
        System.out.println(car);
    }
}

@FunctionalInterface
interface CarFactory {
    Car getCar(String name);
}

class Car {
    private String name;

    public Car(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Car{" +
                "name='" + name + '\'' +
                '}';
    }
}
