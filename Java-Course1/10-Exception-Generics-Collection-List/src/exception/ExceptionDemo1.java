package exception;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 目标：认识异常的体系，搞清楚异常的基本作用
 */
public class ExceptionDemo1 {
    public static void main(String[] args) {
        // showRuntimeException();

        try { // 监视代码，出现异常，会被catch拦截住这个异常
            showCompilationException();
        } catch (ParseException e) {
            e.printStackTrace(); // 打印这个异常信息
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 定义一个方法认识编译异常
    // private static void showCompilationException() throws ParseException, FileNotFoundException {
    private static void showCompilationException() throws Exception {
        System.out.println("=====程序开始=====");

        // 编译异常：编译阶段报错，编译不通过
        String str = "2024-07-09 11:12:13";
        // 把字符串时间解析成Java中的一个日期对象
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = sdf.parse(str); // 编译时异常，提醒程序员这里的程序很容易出错，请注意
        System.out.println(date);

        InputStream inputStream = new FileInputStream("D:/heima.png");

        System.out.println("=====程序结束=====");
    }

    // 定义一个方法认识运行时异常
    private static void showRuntimeException() {
        System.out.println("=====程序开始=====");

        // 运行时异常的特点：编译阶段不报错，运行时出现的异常继承自 RuntimeException
        int[] arr = {1, 2, 3};
        // System.out.println(arr[3]); // ArrayIndexOutOfBoundsException

        // System.out.println(10 / 0); // ArithmeticException

        // 空指针异常
        String str = null;
        System.out.println(str);
        System.out.println(str.length()); // NullPointerException

        // 一旦出现异常，程序会停止，不再向后执行
        System.out.println("=====程序结束=====");
    }
}
