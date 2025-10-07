package edu.hitsz.buff;

public class HealFactory extends BuffFactory{
    public HealBuff createBuff(int x,int y,int sx,int sy) {
        return new HealBuff(x,y,sx,sy);
    }

    private static HealFactory instance = new HealFactory();

    public static HealFactory getInstance() {
        return instance;
    }
    private HealFactory(){};
}
