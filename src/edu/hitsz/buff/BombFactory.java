package edu.hitsz.buff;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;

public class BombFactory extends BuffFactory{
    @Override
    public BaseBuff createBuff(int x,int y,int sx,int sy) {
        return new BombBuff(x,y,sx,sy);
    }

    private static BombFactory instance = new BombFactory();

    public static BombFactory getInstance() {
        return instance;
    }
    private BombFactory(){};
}
