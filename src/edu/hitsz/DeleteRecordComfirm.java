package edu.hitsz;

import edu.hitsz.data.Record;
import edu.hitsz.data.RecordDaoImpl;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class DeleteRecordComfirm extends JFrame{
    public JPanel deleteRecordComfirm;
    private JLabel text2;
    private JButton YButton;
    private JButton NButton;
    private JPanel Paneldown;

    public DeleteRecordComfirm(RecordDaoImpl recordDao,int selectedRow,RecordTable recordTable) {
        YButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                recordDao.doDelete(selectedRow);
                recordDao.updateRanks();
                try {
                    recordDao.printRecordsToFile();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }

               recordTable.updateTable();
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(YButton);
                // 2. 关闭窗口
                frame.dispose();
            }
        });
        NButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(NButton);
                // 2. 关闭窗口
                frame.dispose();
            }
        });
    }
}
