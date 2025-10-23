package edu.hitsz.buff;

import edu.hitsz.application.MusicThread;

public class BombBuff extends BaseBuff{

    public BombBuff(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void BecomeEffective(){
        System.out.println("BombSupply active!");
        new MusicThread("src/videos/bomb_explosion.wav").start();
    }
}
