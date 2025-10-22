package edu.hitsz;

import edu.hitsz.application.Game;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartPanel {
    public JPanel StartPanel;
    private JButton easybutton;
    private JButton normalbutton;
    private JButton hardbutton;
    private JComboBox soundSwitch;

    public StartPanel() {
        easybutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Game game = new Game("Easy");
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(easybutton);
                frame.setContentPane(game);
                frame.revalidate();
                frame.repaint();
                game.action();
            }
        });
        normalbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Game game = new Game("Normal");
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(easybutton);
                frame.setContentPane(game);
                frame.revalidate();
                frame.repaint();
                game.action();
            }
        });
        hardbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Game game = new Game("Hard");
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(easybutton);
                frame.setContentPane(game);
                frame.revalidate();
                frame.repaint();
                game.action();
            }
        });
    }


}
