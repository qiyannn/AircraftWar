package edu.hitsz.shoot;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.Boss;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class CircleShoot implements AbstractShoot {

    private int shootNum = 20;
    //private int power = 100;


    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft) {


        List<BaseBullet> res = new LinkedList<>();
        int centerX = aircraft.getLocationX(); // 敌机中心X坐标
        int centerY = aircraft.getLocationY() ; // 敌机中心Y坐标

        int radius = 30; // 环形半径，可根据需要调整
        BaseBullet bullet;
        for (int i = 0; i < shootNum; i++) {
            // 计算每颗子弹在圆环上的角度（均匀分布）
            double angle = i * (2 * Math.PI / shootNum);

            // 计算子弹在圆环上的初始位置
            int bulletX = centerX + (int)(radius * Math.cos(angle));
            int bulletY = centerY + (int)(radius * Math.sin(angle));

            // 计算子弹的速度方向（沿半径方向向外）
            int speedX = (int)(5 * Math.cos(angle)); // 速度值5可根据需要调整
            int speedY = (int)(5 * Math.sin(angle));

            if(aircraft instanceof Boss) bullet = new EnemyBullet(bulletX, bulletY, speedX, speedY, aircraft.power);
            else bullet = new HeroBullet(bulletX, bulletY, speedX, speedY, aircraft.power);
            res.add(bullet);
        }
        return res;
    }
}
