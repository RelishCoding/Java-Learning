package exception;

import java.io.FileInputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 掌握异常的处理方案1：
 * 底层异常都抛出给最外层调用者，最外层捕获异常，记录异常，响应合适信息给用户
 */
public class ExceptionDemo5 {
    public static void main(String[] args) {
        System.out.println("=====程序开始=====");
        try {
            show();
            System.out.println("这次操作成功了");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("这次操作失败了");
        }
        System.out.println("=====程序结束=====");
    }

    public static void show() throws Exception {
        String str = "2024-07-09 11:12:13";
        // 把字符串时间解析成Java中的一个日期对象
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = sdf.parse(str); // 编译时异常
        System.out.println(date);

        InputStream is = new FileInputStream("D:/meinv.png");
    }
}
