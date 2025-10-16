package edu.hitsz.shoot;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class StraightShoot implements AbstractShoot {
    public int direction = -1;
    private int shootNum = 1;


    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft) {
       if (aircraft instanceof EliteEnemy)  direction = 1;

        List<BaseBullet> res = new LinkedList<>();
        int x = aircraft.getLocationX();
        int y = aircraft.getLocationY() + direction*2;
        int speedX = 0;
        int speedY = aircraft.getSpeedY() + direction*5;
        BaseBullet bullet;
        for(int i=0; i<shootNum; i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹横向分散
            if (aircraft instanceof EliteEnemy) bullet = new EnemyBullet(x + (i*2 - shootNum + 1)*10, y, speedX, speedY, aircraft.power);
            else bullet = new HeroBullet(x + (i*2 - shootNum + 1)*10, y, speedX, speedY, aircraft.power);
            res.add(bullet);
        }
        return res;
    }
}
