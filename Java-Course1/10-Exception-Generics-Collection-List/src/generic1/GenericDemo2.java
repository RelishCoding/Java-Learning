package generic1;

/**
 * 学会自定义泛型类
 */
public class GenericDemo2 {
    public static void main(String[] args) {
        // 需求：模拟ArrayList集合自定义一个集合MyArrayList
        MyArrayList<String> myList = new MyArrayList<>();
        myList.add("hello");
        myList.add("world");
        myList.add("java");
        myList.add("php");
        // myList.add(555); // 报错

        System.out.println(myList.remove("world"));

        System.out.println(myList);
    }
}
