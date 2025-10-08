package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;

import java.util.LinkedList;
import java.util.List;

public  class Boss extends AbstractAircraft{
    /**
     * 子弹一次发射数量
     */
    private int shootNum = 20;

    /**
     * 子弹伤害
     */
    private int power = 100;



    public Boss(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
    }


    @Override
    public void forward() {
        super.forward();
        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT) {
            vanish();
        }
    }


    @Override
    public List<BaseBullet> shoot() {
        List<BaseBullet> res = new LinkedList<>();
        int centerX = this.getLocationX(); // 敌机中心X坐标
        int centerY = this.getLocationY() ; // 敌机中心Y坐标

        int radius = 30; // 环形半径，可根据需要调整

        for (int i = 0; i < shootNum; i++) {
            // 计算每颗子弹在圆环上的角度（均匀分布）
            double angle = i * (2 * Math.PI / shootNum);

            // 计算子弹在圆环上的初始位置
            int bulletX = centerX + (int)(radius * Math.cos(angle));
            int bulletY = centerY + (int)(radius * Math.sin(angle));

            // 计算子弹的速度方向（沿半径方向向外）
            int speedX = (int)(5 * Math.cos(angle)); // 速度值5可根据需要调整
            int speedY = (int)(5 * Math.sin(angle));

            BaseBullet bullet = new EnemyBullet(bulletX, bulletY, speedX, speedY, power);
            res.add(bullet);
        }
        return res;
    }


}
