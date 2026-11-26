package com.itheima;

import javax.swing.*;

// 自定义窗口类，创建对象，展示一个主窗口
public class MainFrame extends JFrame {
    // 准备一个数组，存储数字色块的行列位置（4行4列）
    private int[][] imageData = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
    };

    // 图片位置
    private static final String imagePath = "stone-maze/src/image/";

    public MainFrame() {
        // 1、调用一个初始化方法：初始化窗口大小等信息
        initFrame();
        // 打乱数组色块的顺序，再展示图片
        initRandomArray();
        // 2、初始化界面：展示数字色块
        initImage();
        // 3、初始化系统菜单，点击弹出菜单：退出系统和重启游戏
        initMenu();

        // 设置窗口的显示
        this.setVisible(true);
    }

    private void initFrame() {
        // 设置窗口的标题
        this.setTitle("石头迷阵 V1.0");
        // 设置窗口的宽高
        this.setSize(465,575);
        // 设置窗口的关闭方式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置窗口的居中显示
        this.setLocationRelativeTo(null);
        // 设置布局方式为绝对位置定位
        this.setLayout(null);
    }

    private void initRandomArray() {
        // 打乱二维数组中的元素顺序
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                // 随机两个行列位置，让这两个位置交换
                int i1 = (int) (Math.random() * imageData.length);
                int j1 = (int) (Math.random() * imageData.length);
                int i2 = (int) (Math.random() * imageData.length);
                int j2 = (int) (Math.random() * imageData.length);

                int temp = imageData[i1][j1];
                imageData[i1][j1] = imageData[i2][j2];
                imageData[i2][j2] = temp;
            }
        }
    }

    private void initImage() {
        // 1、展示一个行列矩阵的图片色块依次铺满窗口（4 * 4）
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                // 获取图片的名称
                String imageName = imageData[i][j] + ".png";
                // 2、创建一个JLabel对象，设置图片给它展示
                JLabel label = new JLabel();
                // 3、设置图片到label对象中去
                label.setIcon(new ImageIcon(imagePath + imageName));
                // 4、设置图片位置
                label.setBounds(20 + j * 100, 60 + i * 100, 100, 100);
                // 5、把图片展示到窗口上
                this.add(label);
            }
        }

        // 设置窗口的背景图片
        JLabel background = new JLabel(new ImageIcon(imagePath + "background.png"));
        background.setBounds(0, 0, 450, 484);
        this.add(background);
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar(); // 创建一个菜单条
        JMenu menu = new JMenu("系统"); // 创建一个菜单
        JMenuItem exitJi = new JMenuItem("退出游戏");
        menu.add(exitJi); // 添加一个菜单项
        exitJi.addActionListener(e -> {
            dispose(); // 关闭窗口
        });
        // 添加一个菜单项，重启游戏
        JMenuItem restartJi = new JMenuItem("重启游戏");
        menu.add(restartJi);
        restartJi.addActionListener(e -> {
            // todo 重启游戏: 从新打乱二维数组重的顺序。重新刷新界面。
            // initRandomArray();
            // initImage();
        });
        menuBar.add(menu); // 添加到菜单条中
        this.setJMenuBar(menuBar);
    }
}
