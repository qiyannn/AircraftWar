package edu.hitsz.aircraft;

import edu.hitsz.shoot.AbstractShoot;
import edu.hitsz.shoot.CircleShoot;

public class BossFactory extends EnemyFactory{
   AbstractShoot shoot = new CircleShoot();
    @Override
    public Boss createEnemy(int x, int y, int sx, int sy, int hp) {
        return new Boss(x,y,sx,sy,hp,shoot);
    }
    private static BossFactory  instance = new BossFactory();

    public static BossFactory getInstance() {
        return instance;
    }
    private BossFactory(){};
}
