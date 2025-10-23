package edu.hitsz.application;

import edu.hitsz.StartPanel;

import javax.swing.*;
import java.awt.*;

import static edu.hitsz.application.ConstantDefine.WINDOW_HEIGHT;
import static edu.hitsz.application.ConstantDefine.WINDOW_WIDTH;

/**
 * 程序入口
 * @author hitsz
 */
public class Main {



    public static void main(String[] args) {

        System.out.println("Hello Aircraft War");
        // 获得屏幕的分辨率，初始化 Frame
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        JFrame startFrame = new JFrame("Aircraft War");

        startFrame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        startFrame.setResizable(false);
        //设置窗口的大小和位置,居中放置
        startFrame.setBounds(((int) screenSize.getWidth() - WINDOW_WIDTH) / 2, 0,
                WINDOW_WIDTH, WINDOW_HEIGHT);

        startFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        startFrame.setContentPane(new StartPanel().StartPanel);


        startFrame.setVisible(true);





//        Game game = new Game();
//        frame.add(game);
//        frame.setVisible(true);
//        game.action();
    }
}
