package generic2;

/**
 * 搞清楚泛型接口的基本作用
 */
public class GenericDemo3 {
    public static void main(String[] args) {
        // 需求：项目需要对学生数据和老师数据都能进行增删改查操作
        StudentDataImpl studentData = new StudentDataImpl();
        studentData.add(new Student());
        studentData.delete(new Student());
        studentData.update(new Student());
        Student s = studentData.query(1);
        System.out.println(s);

        TeacherDataImpl teacherData = new TeacherDataImpl();
        teacherData.add(new Teacher());
        teacherData.add(new Teacher());
        teacherData.update(new Teacher());
        Teacher query = teacherData.query(2);
        System.out.println(query);
    }
}
