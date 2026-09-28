package methodreference;

public class Student {
    private String name;
    private int age;
    private double height;
    private char sex;

    public Student() {
    }

    public Student(String name, int age, double height, char sex) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.sex = sex;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", height=" + height +
                ", sex=" + sex +
                '}';
    }

    // 静态方法
    public static int compareByAge(Student s1, Student s2) {
        return s1.getAge() - s2.getAge();
    }

    // 实例方法
    public int compareByHeight(Student s1, Student s2) {
        // 按照身高比较
        return Double.compare(s1.getHeight(), s2.getHeight());
    }
}
