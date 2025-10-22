package edu.hitsz;

import edu.hitsz.data.Record;
import edu.hitsz.data.RecordDaoImpl;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class AddRecordComfirm extends JFrame{
    public JPanel AddRecordComfirm;
    private JTextField textField1;
    private JButton NO;
    private JButton YES;
    private JPanel textlabel;
    private JLabel label;
    RecordDaoImpl recordDao = new RecordDaoImpl();


    public AddRecordComfirm(Record record,RecordTable recordTable) {
        NO.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(NO);
                // 2. 关闭窗口
                frame.dispose();
            }
        });
        YES.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = textField1.getText();
                record.setName(username);
                try {
                    recordDao.loadRecordsFromFile();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                recordDao.doAdd(record);
                recordDao.updateRanks();
                try {
                    recordDao.printRecordsToFile();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

                recordTable.updateTable();
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(YES);
                // 2. 关闭窗口
                frame.dispose();
            }
        });

        label.setText("游戏结束，您的得分为 " + record.getScore() + "！请输入用户名以记录成绩：");


    }
}
