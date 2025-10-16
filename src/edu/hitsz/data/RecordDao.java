package edu.hitsz.data;

import java.io.IOException;
import java.util.List;

public interface RecordDao {
    void doAdd(Record record);
    void doDelete(int rank);
    List<Record> getAllRecords();
    void findByRank(int rank);

    void updateRanks();
    void printRecordsToTerminal();
    void printRecordsToFile() throws IOException;
    void loadRecordsFromFile() throws IOException;
}
