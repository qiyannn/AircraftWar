package edu.hitsz.data;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RecordDaoImpl implements RecordDao{
    private List<Record> records;

    public  RecordDaoImpl(){
        records = new ArrayList<Record>();
    }

    @Override
    public List<Record> getAllRecords(){
        return records;
    }

    @Override
    public void doDelete(int index) {
        if (index < 0 || index >= records.size()) {
            System.out.println("Index out of range: " + index);
            return;
        }
        Record removed = records.remove(index);
        System.out.println("Delete Record: rank[" + removed.getRank() + "], name[" + removed.getGamerName() + "]");
        // 重新整理名次并持久化（可选）
        updateRanks();
        try {
            printRecordsToFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void findByRank(int rank){
        for(Record item:records){
            if(item.getRank()==rank){
                System.out.println("Find Record:rank["+rank+"]");
                return;
            }
        }
        System.out.println("Cannot find this rank!");
    }
    //新增图书
    @Override
    public void doAdd(Record record){
        records.add(record);
        System.out.println("Add new Record:ID["+record.getRank()+"]");
    }

    @Override
    public void updateRanks() {
        // 按分数从高到低排序
        records.sort(Comparator.comparingInt(Record::getScore).reversed());
        // 更新排名
        for (int i = 0; i < records.size(); i++) {
            records.get(i).setRank(i + 1);
        }
    }

    @Override
    public void printRecordsToTerminal(){
        for (Record record:records){
            System.out.println("第"+record.getRank()+"名:"+record.getGamerName()+","+record.getScore()+","+record.getTime());
        }
    }

    @Override
    public void printRecordsToFile() throws IOException {
        String filePath = "records.txt";
        String content;
        BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false));
        for (Record record:records){
            content = "第"+record.getRank()+"名:"+record.getGamerName()+","+record.getScore()+","+record.getTime()+"\n";

            writer.write(content);
        }
        writer.flush();
    }

    @Override
    public void loadRecordsFromFile() throws IOException {
        String filePath = "records.txt";
        List<Record> loadedRecords = new ArrayList<>();

        File file = new File(filePath);

        // 若文件不存在则自动创建（包括上级目录）
        if (!file.exists()) {
             // 创建上级目录
            file.createNewFile();           // 创建空文件
            System.out.println("首次运行，已自动创建记录文件: " + file.getAbsolutePath());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // 跳过空行
                if (line.trim().isEmpty()) continue;

                // 示例行: 第1名:Alice,1200,2025-10-16T23:05:32
                try {
                    // 先去掉前缀“第”和“名:”
                    Record record = getRecord(line);
                    loadedRecords.add(record);
                } catch (Exception e) {
                    System.err.println("跳过格式错误的行: " + line);
                }
            }
        }

        // 更新当前记录列表
        this.records = loadedRecords;
    }

    private static Record getRecord(String line) {
        int rankStart = line.indexOf("第") + 1;
        int rankEnd = line.indexOf("名:");
        int rank = Integer.parseInt(line.substring(rankStart, rankEnd));

        // 拆分剩余部分
        String remaining = line.substring(rankEnd + 2); // 从“名:”后面开始
        String[] parts = remaining.split(",");

        String gamerName = parts[0];
        int score = Integer.parseInt(parts[1]);
        LocalDateTime time = LocalDateTime.parse(parts[2]);

        Record record = new Record(score, gamerName, rank, time);
        return record;
    }
}
