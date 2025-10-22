package edu.hitsz.application;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class MusicThread extends Thread{
    @Override
    public void run(){
        InputStream stream =new ByteArrayInputStream(samples);
        play(stream);
    }
}
