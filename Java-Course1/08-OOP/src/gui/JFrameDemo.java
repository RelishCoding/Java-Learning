package gui;

import javax.swing.*;

/**
 * 快速入门GUI Swing编程
 */
public class JFrameDemo {
    public static void main(String[] args) {
        // 创建一个窗口，有一个登录按钮
        JFrame frame = new JFrame();
        frame.setSize(400, 300); // 设置窗口大小
        frame.setLocationRelativeTo(null); // 设置窗口居中
        // 设置关闭窗口的默认操作：关闭窗口退出程序
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(); // 创建一个面板
        frame.add(panel); // 将面板添加到窗口中

        JButton button = new JButton("登录"); // 创建一个按钮
        panel.add(button); // 将按钮添加到面板中

        frame.setVisible(true); // 显示窗口
    }
}
