## AI 结合 GUI 开发一个石头迷阵的游戏

最终效果：

![image1](assets/image1.png)

### 准备环节

* 创建一个模块用于开发石头迷阵游戏，模块名称取名为：stone-maze
* 导入项目需要的资源包到 src 目录下：主要是一些图片文件，在 image 文件夹下。
* 创建项目包：`com.itheima`

### 1、创建石头迷阵的界面

* 定义主界面类 MainFrame 继承 JFrame，即自定义窗口。

* 初始化窗口大小

* 初始化界面图片

* 初始化界面菜单：退出系统、重启游戏。

```java
public class MainFrame extends JFrame {
    // 图片位置
    public static final String IMAGE_PATH = "stonemaze/image/";
    // 准备一个数组，存储数字色块的行列位置（4行4列）
    private int[][] data = new int[][]{
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
    };

    public MainFrame() {
        // 1、初始化窗口大小等信息
        initFrame();
        // 2、初始化界面信息，展示图片
        // 需要定义一个二维数组展示图片的位置，然后按照二位数组的图片名称依次在窗口上展示图片
        initImage();
        // 3、初始化系统菜单，点击弹出菜单：退出系统和重启游戏
        initMenu();

        // 必须最后设置界面可见
        this.setVisible(true);
    }

    private void initMenu() {
        // 在主界面上方展示一个系统菜单，菜单下展示重启游戏和退出程序两个功能
        JMenuBar menuBar = new JMenuBar(); // 创建一个菜单条
        JMenu menu = new JMenu("系统菜单"); // 创建一个菜单
        JMenuItem restartItem = new JMenuItem("重启游戏");
        restartItem.addActionListener(e -> {
            System.out.println("重启游戏！");
        });
        JMenuItem exitItem = new JMenuItem("退出程序");
        exitItem.addActionListener(e -> {
            // 退出程序，销毁窗口即可
            this.dispose();
        });
        menu.add(restartItem);
        menu.add(exitItem);
        menuBar.add(menu);
        this.setJMenuBar(menuBar);
    }

    // 在窗口上展示图片
    private void initImage() {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                // 获取图片名称
                String imageName = data[i][j] + ".png";
                // 创建图片对象
                ImageIcon imageIcon = new ImageIcon(IMAGE_PATH + imageName);
                // 创建图片标签
                JLabel jLabel = new JLabel(imageIcon);
                // 设置图片标签的位置
                jLabel.setBounds(20 + j * 100, 60 + i * 100, 100, 100);
                this.add(jLabel);
            }
        }

        // 设置窗口的背景图片
        JLabel background = new JLabel(new ImageIcon(IMAGE_PATH + "background.png"));
        background.setBounds(0, 0, 450, 484);
        this.add(background);
    }

    private void initFrame() {
        // 设置窗口的标题
        this.setTitle("石子迷阵 v1.0");
        // 设置窗口的大小
        this.setSize(465, 580);
        // 设置窗口的位置
        this.setLocationRelativeTo(null);
        // 设置窗口的关闭方式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置布局方式为绝对位置定位
        this.setLayout(null);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
```

* 创建启动类 App

```java
public class App {
    public static void main(String[] args) {
        new MainFrame();
    }
}
```

### 2、打乱顺序

打乱界面的图片顺序，让游戏具备可玩性。

设计一个方法 `initRandomArray()` 来打乱二维数组中的元素顺序

完成代码如下：

```java
package com.itheima;

import javax.swing.*;

public class MainFrame extends JFrame {
    // ...

    public MainFrame() {
        // 1、初始化窗口大小等信息
        initFrame();
        // 打乱二维数组中的元素顺序
        initRandomArray();
        // 2、初始化界面信息，展示图片
        // 需要定义一个二维数组展示图片的位置，然后按照二位数组的图片名称依次在窗口上展示图片
        initImage();
        // 3、初始化系统菜单，点击弹出菜单：退出系统和重启游戏
        initMenu();
        // 必须最后设置界面可见
        this.setVisible(true);
    }

   private void initRandomArray() {
        // 打乱二维数组中的元素顺序
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                // 随机两个行列位置，让这两个位置交换。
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

    private void initMenu() {
        // ...
    }

    // 在窗口上展示图片
    private void initImage() {
        // ...
    }

    private void initFrame() {
        // ...
    }
}
```

### 3、控制上下左右移动

* 给窗口绑定上下左右按键事件

* 控制位置的交换
  * 定位当前空白色块的位置

  * 根据用户点击的方位确定交换哪个数据，到数组中交换

* 重新绘制主界面的内容
  * 让主界面按照二维数组的最新内容刷新界面

方向枚举：

```java
public enum Direction {
    UP, DOWN, LEFT, RIGHT;
}
```

修改后的 MainFrame：

```java
package com.itheima;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// 自定义窗口类，创建对象，展示一个主窗口
public class MainFrame extends JFrame {
    // ...
    
    // 定义两个整数变量记录当前空白色块的位置
    private int row; // 行索引
    private int col; // 列索引

    public MainFrame() {
        // 1、调用一个初始化方法：初始化窗口大小等信息
        initFrame();
        // 打乱数组色块的顺序，再展示图片
        initRandomArray();
        // 2、初始化界面：展示数字色块
        initImage();
        // 3、初始化系统菜单，点击弹出菜单：退出系统、重启游戏
        initMenu();
        // 4、给当前窗口绑定上下左右按键事件。
        initKeyPressEvent();
        // 设置窗口的显示
        this.setVisible(true);
    }

    private void initKeyPressEvent() {
        // ...
    }

    // 控制数据交换和图片移动
    private void switchAndMove(Direction direction) {
        // 判断图片的方向，再控制图片移动
        switch (direction) {
            case UP:
                // 上交换的条件是行必须 > 0，然后才能交换
                if (row > 0) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row - 1  col
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row - 1][col];
                    imageData[row - 1][col] = temp;
                    // 更新当前空白色块的位置
                    row--;
                    // count++;
                }
                break;
            case DOWN:
                if (row < imageData.length - 1) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row + 1  col
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row + 1][col];
                    imageData[row + 1][col] = temp;
                    // 更新当前空白色块的位置
                    row++;
                    // count++;
                }
                break;
            case LEFT:
                // 左交换的条件是空白色块的列必须大于0
                if (col > 0) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row  col - 1
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row][col - 1];
                    imageData[row][col - 1] = temp;
                    // 更新当前空白色块的位置
                    col--;
                    // count++;
                }
                break;
            case RIGHT:
                if (col < imageData.length - 1) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row  col + 1
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row][col + 1];
                    imageData[row][col + 1] = temp;
                    // 更新当前空白色块的位置
                    col++;
                    // count++;
                }
                break;
        }
        
        // 重新刷新界面
        initImage();
    }

    private void initRandomArray() {
        // 打乱二维数组中的元素顺序
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                // 随机两个行列位置，让这两个位置交换。
                int i1 = (int) (Math.random() * imageData.length);
                int j1 = (int) (Math.random() * imageData.length);
                int i2 = (int) (Math.random() * imageData.length);
                int j2 = (int) (Math.random() * imageData.length);

                int temp = imageData[i1][j1];
                imageData[i1][j1] = imageData[i2][j2];
                imageData[i2][j2] = temp;
            }
        }

        // 定位空白色块的位置
        // 去二维数组中遍历每个数据，只要发现这个数据等于0，这个位置就是空白色块的位置
        OUT:
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                if (imageData[i][j] == 0) {
                    // 定位到空白色块的位置。
                    row = i;
                    col = j;
                    break OUT; // 跳出循环
                }
            }
        }
    }

    private void initMenu() {
        // ...
    }

    private void initImage() {
        // 先清空窗口上的全部图层
        this.getContentPane().removeAll();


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

        // 刷新图层,重新绘制
        this.repaint();
    }

    private void initFrame() {
        // ...
    }
}
```

### 4、判断是否通关

用户每操作一步，需要立即判断是否已经通关，如果通过，需要显示胜利的标记。

![image2](assets/image2.png)

```java
// ...

// 定义一个二维数组，用来存储最终游戏成功的数据顺序
private int[][] winData = new int[][]{
        {1, 2, 3, 4},
        {5, 6, 7, 8},
        {9, 10, 11, 12},
        {13, 14, 15, 0}
};

public MainFrame() {
    // 1、调用一个初始化方法：初始化窗口大小等信息
    initFrame();
    // 打乱数组色块的顺序，再展示图片
    initRandomArray();
    // 2、初始化界面：展示数字色块
    initImage();
    // 3、初始化系统菜单，点击弹出菜单：退出系统和重启游戏
    initMenu();
    // 4、给当前窗口绑定上下左右按键事件
    initKeyPressEvent();

    // 设置窗口的显示
    this.setVisible(true);
}

private void initFrame() {
    // ...
}

private void initRandomArray() {
    // ...
}

private void initImage() {
    // 先清空窗口上的全部图层
    this.getContentPane().removeAll();

    // 判断是否赢了
    if (isWin()) {
        // 展示胜利的图片
        JLabel label = new JLabel(new ImageIcon(imagePath + "win.png"));
        label.setBounds(124, 230, 266, 88);
        this.add(label);
    }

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

    // 刷新图层，重新绘制
    this.repaint();
}

private boolean isWin() {
    // 判断两个二维数组内容是否一样，只要有一个位置的数据不一样，说明没有赢
    for (int i = 0; i < imageData.length; i++) {
        for (int j = 0; j < imageData[i].length; j++) {
            if (imageData[i][j] != winData[i][j]) {
                return false;
            }
        }
    }
    // 赢了
    return true;
}

private void initMenu() {
    // ...
}

private void initKeyPressEvent() {
    // ...
}

// 控制数据交换和图片移动
private void switchAndMove(Direction direction) {
    // ...  
}
```

### 5、统计移动步骤、重启游戏

* 每成功移动一步，都需要累加一次步数。
* 定义一个变量用于累加步数，并实时展示到界面上。

```java
package com.itheima;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// 自定义窗口类，创建对象，展示一个主窗口
public class MainFrame extends JFrame {
    // ...

    private int count; // 统计总共移动的步数

    public MainFrame() {
        // 1、调用一个初始化方法：初始化窗口大小等信息
        initFrame();
        // 打乱数组色块的顺序，再展示图片
        initRandomArray();
        // 2、初始化界面：展示数字色块
        initImage();
        // 3、初始化系统菜单，点击弹出菜单：退出系统和重启游戏
        initMenu();
        // 4、给当前窗口绑定上下左右按键事件
        initKeyPressEvent();

        // 设置窗口的显示
        this.setVisible(true);
    }

    private void initFrame() {
        // ...
    }

    private void initRandomArray() {
        // ...
    }

    private void initImage() {
        // 先清空窗口上的全部图层
        this.getContentPane().removeAll();

        // 刷新界面时，可以给界面显示步数
        // 给窗口添加一个展示文字的组件
        JLabel countTxt = new JLabel("当前移动" + count + "步");
        countTxt.setBounds(20, 20, 100, 20);
        // 把文字展示成红色
        countTxt.setForeground(Color.RED);
        // 加粗
        countTxt.setFont(new Font("楷体", Font.BOLD, 12));
        this.add(countTxt);

        // 判断是否赢了
        if (isWin()) {
            // 展示胜利的图片
            JLabel label = new JLabel(new ImageIcon(imagePath + "win.png"));
            label.setBounds(124, 230, 266, 88);
            this.add(label);
        }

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

        // 刷新图层，重新绘制
        this.repaint();
    }

    private boolean isWin() {
        // ...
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
            // 重启游戏：重新打乱二维数组中的顺序，重新刷新界面
            count = 0;
            initRandomArray();
            initImage();
        });
        menuBar.add(menu); // 添加到菜单条中
        this.setJMenuBar(menuBar);
    }

    private void initKeyPressEvent() {
        // ...
    }

    // 控制数据交换和图片移动
    private void switchAndMove(Direction direction) {
        // 判断图片的方向，再控制图片移动
        switch (direction) {
            case UP:
                // 上交换的条件是行必须 > 0，然后才能交换
                if (row > 0) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row - 1  col
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row - 1][col];
                    imageData[row - 1][col] = temp;
                    // 更新当前空白色块的位置
                    row--;
                    count++;
                }
                break;
            case DOWN:
                if (row < imageData.length - 1) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row + 1  col
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row + 1][col];
                    imageData[row + 1][col] = temp;
                    // 更新当前空白色块的位置
                    row++;
                    count++;
                }
                break;
            case LEFT:
                // 左交换的条件是空白色块的列必须大于0
                if (col > 0) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row  col - 1
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row][col - 1];
                    imageData[row][col - 1] = temp;
                    // 更新当前空白色块的位置
                    col--;
                    count++;
                }
                break;
            case RIGHT:
                if (col < imageData.length - 1) {
                    // 当前空白色块位置：rol  col
                    // 需要被交换的位置：row  col + 1
                    int temp = imageData[row][col];
                    imageData[row][col] = imageData[row][col + 1];
                    imageData[row][col + 1] = temp;
                    // 更新当前空白色块的位置
                    col++;
                    count++;
                }
                break;
        }

        // 重新刷新界面
        initImage();
    }
}
```

### 6、拓展问题

数字华容道的乱序操作，并不是可以随意打乱的，必须满足一定的算法去打乱顺序，这样才是有解的，才能让玩家恢复到有序。

目前游戏中采用的随机打乱，有可能出现下图所示的无解的情况

![image3](assets/image3.png)

有没有简单一点的算法？

可以用代码模拟人去不断随便交换空白色块与其上下左右色块的位置，保证最后一定能还原出顺序排列的样子。

