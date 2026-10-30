package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventDemo3 {
    public static void main(String[] args) {
        // 第三种：自定义窗口，让窗口对象实现事件接口
        MyLoginFrame myLoginFrame = new MyLoginFrame();
        myLoginFrame.setVisible(true);
    }
}

// 自定义窗口
class MyLoginFrame extends JFrame implements ActionListener {
    public MyLoginFrame() {
        // 设置窗口的标题
        this.setTitle("登录页面");
        // 设置窗口大小
        this.setSize(400, 300);
        // 设置窗口居中
        this.setLocationRelativeTo(null);
        // 设置关闭窗口的默认操作：关闭窗口退出程序
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        init(); // 初始化窗口上的组件
    }

    private void init() {
        JPanel panel = new JPanel();
        this.add(panel);

        // 创建一个登录按钮
        JButton button = new JButton("登录");
        button.addActionListener(this);
        panel.add(button);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "登录按钮被点击了");
    }
}
