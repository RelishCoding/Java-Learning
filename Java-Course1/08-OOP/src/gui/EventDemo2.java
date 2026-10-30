package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventDemo2 {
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

        // 第一种写法：提供实现类，创建实现类对象代表事件监听器对象
        button.addActionListener(new MyActionListener(frame));

        frame.setVisible(true); // 显示窗口

        // 第二种：直接使用匿名内部类的对象，代表事件监听对象
    }
}

class MyActionListener implements ActionListener {
    private JFrame frame;
    public MyActionListener(JFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(frame, "点击了登录按钮");
    }
}
