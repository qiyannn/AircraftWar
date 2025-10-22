package edu.hitsz;

import edu.hitsz.data.Record;
import edu.hitsz.data.RecordDaoImpl;

import javax.imageio.IIOException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

import static edu.hitsz.ConstantDefine.WINDOW_HEIGHT;
import static edu.hitsz.ConstantDefine.WINDOW_WIDTH;

public class RecordTable extends JFrame {
    private JTable table1;
    private JButton deleteRecord;
    private JScrollPane scrollPane;
    private JPanel top;
    private JLabel text;
    public JPanel RecordTable;
    RecordDaoImpl recordDao = new RecordDaoImpl();
    String[] columnName = {"名次","玩家名","得分","记录时间"};
    String[][]tableData={};


    public void updateTable(){
        setVisibleTable();
    }

    public RecordTable(String name,String mode) throws IOException {
        super(name);
        text.setText("难度："+mode);

        deleteRecord.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table1.getSelectedRow();
                DeleteRecordComfirm deleteFrame = new DeleteRecordComfirm(recordDao,selectedRow,RecordTable.this);

                deleteFrame.setName("请选择其中一项：");
                // 设置窗口大小（缩小一点）

                deleteFrame.setSize(WINDOW_WIDTH / 2, WINDOW_HEIGHT / 4);

                // 不允许用户调整大小
                deleteFrame.setResizable(false);

                // 窗口居中
                deleteFrame.setLocationRelativeTo(null);
                deleteFrame.setJMenuBar(null);
                deleteFrame.setVisible(true);
                deleteFrame.setContentPane(deleteFrame.deleteRecordComfirm);

            }


        });



        setVisibleTable();

    }

    private void setVisibleTable(){
        try {
            recordDao.loadRecordsFromFile();
            List<Record> records = recordDao.getAllRecords();

            // 构建二维数组
            tableData = new String[records.size()][4];
            for (int i = 0; i < records.size(); i++) {
                Record r = records.get(i);
                tableData[i][0] = String.valueOf(r.getRank());
                tableData[i][1] = r.getGamerName();
                tableData[i][2] = String.valueOf(r.getScore());
                tableData[i][3] = r.getTime().toString();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        DefaultTableModel model = new DefaultTableModel(tableData, columnName){
            @Override
            public boolean isCellEditable(int row, int col){
                return false;
            }
        };

        table1.setModel(model);
        scrollPane.setViewportView(table1);
    }
}
