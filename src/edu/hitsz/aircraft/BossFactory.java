package edu.hitsz.aircraft;

public class BossFactory extends EnemyFactory{
    @Override
    public Boss createEnemy(int x,int y,int sx,int sy,int hp){
        return new Boss(x,y,sx,sy,hp);
    }
    private static BossFactory  instance = new BossFactory();

    public static BossFactory getInstance() {
        return instance;
    }
    private BossFactory(){};
}
