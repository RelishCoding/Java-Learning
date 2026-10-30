package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class EventDemo1 {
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

        // 给按钮绑定点击事件监听器
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 一旦点击了按钮，就会触发这个方法执行
                // e是事件对象，封装了事件相关信息
                JOptionPane.showMessageDialog(frame, "点击了登录");
            }
        });

        // 监听用户键盘上下左右四个按键的事件
        // 给窗口整体绑定按键事件
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // 获取键盘按键的编码
                int keyCode = e.getKeyCode();
                // 判断按键编码是否是上下左右
                if (keyCode == KeyEvent.VK_UP) {
                    System.out.println("用户点击了上");
                } else if (keyCode == KeyEvent.VK_DOWN) {
                    System.out.println("用户点击了下");
                } else if (keyCode == KeyEvent.VK_LEFT) {
                    System.out.println("用户点击了左");
                } else if (keyCode == KeyEvent.VK_RIGHT) {
                    System.out.println("用户点击了下");
                }
            }
        });

        frame.setVisible(true); // 显示窗口
        // 让窗口成为焦点
        frame.requestFocus();
    }
}
