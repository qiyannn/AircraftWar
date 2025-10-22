package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.shoot.AbstractShoot;
import edu.hitsz.shoot.ScatterShoot;

import java.util.LinkedList;
import java.util.List;

import static edu.hitsz.ConstantDefine.WINDOW_HEIGHT;

public class ElitePlus extends AbstractAircraft {

    /**
     * 子弹一次发射数量
     */
   // private int shootNum = 3;

    /**
     * 子弹伤害
     */
   // private int power = 100;

    /**
     * 子弹射击方向 (向上发射：1，向下发射：-1)
     */
    private int direction = 1;

    public ElitePlus(int locationX, int locationY, int speedX, int speedY, int hp, AbstractShoot shoot) {
        super(locationX, locationY, speedX, speedY, hp,shoot);
        this.power = 100;
    }



    @Override
    public void forward() {
        super.forward();
        // 判定 y 轴向下飞行出界
        if (locationY >= WINDOW_HEIGHT) {
            vanish();
        }
    }


    @Override
    public List<BaseBullet> shoot() {

        return shoot.shoot(this);
    }
}
