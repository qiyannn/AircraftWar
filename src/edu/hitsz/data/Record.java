package edu.hitsz.data;

import java.time.LocalDateTime;
import java.util.Timer;

public class Record {
    private int score;
    private String gamerName;
    private int rank;
    private LocalDateTime time;

    public Record(int score,String gamerName,int rank,LocalDateTime time){
        this.score = score;
        this.time = time;
        this.gamerName = gamerName;
        this.rank = rank;
    }

    public int getScore(){
        return score;
    }
    public String getGamerName(){
        return gamerName;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
    public void setName(String str) {
        this.gamerName = str;
    }

    public LocalDateTime getTime() {
        return time;
    }
}
