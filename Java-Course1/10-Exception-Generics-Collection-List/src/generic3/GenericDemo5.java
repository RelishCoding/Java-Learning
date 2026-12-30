package generic3;

import generic2.Student;

import java.util.ArrayList;

/**
 * 理解通配符和上下限
 */
public class GenericDemo5 {
    public static void main(String[] args) {
        ArrayList<XiaomiCar> xiaomiCars = new ArrayList<>();
        xiaomiCars.add(new XiaomiCar());
        xiaomiCars.add(new XiaomiCar());
        go(xiaomiCars);

        ArrayList<LXCar> lxCars = new ArrayList<>();
        lxCars.add(new LXCar());
        lxCars.add(new LXCar());
        go(lxCars);

        ArrayList<BYDCar> bydCars = new ArrayList<>();
        bydCars.add(new BYDCar());
        bydCars.add(new BYDCar());
        go(bydCars);

        // ArrayList<Student> students = new ArrayList<>();
        // go(students); // 报错
    }

    // public static void go(ArrayList<Car> cars) { // 不能这么写
    // 虽然XiaomiCar和BYDCar是Car的子类，但是ArrayList<XiaomiCar>、ArrayList<BYDCar>和ArrayList<Car>是没有任何关系
    public static void go(ArrayList<? extends Car> cars) {

    }
}
