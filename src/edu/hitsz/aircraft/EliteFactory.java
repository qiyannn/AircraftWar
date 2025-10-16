package edu.hitsz.aircraft;

import edu.hitsz.shoot.AbstractShoot;
import edu.hitsz.shoot.StraightShoot;

public class EliteFactory extends EnemyFactory {
    private AbstractShoot shoot = new StraightShoot();

    public EliteEnemy createEnemy(int x,int y,int sx,int sy,int hp){
        return new EliteEnemy(x,y,sx,sy,hp,shoot);
    }
    private static EliteFactory instance = new EliteFactory();

    public static EliteFactory getInstance() {
        return instance;
    }
    private EliteFactory(){};
}
