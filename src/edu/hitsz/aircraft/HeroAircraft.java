package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.shoot.AbstractShoot;
import edu.hitsz.shoot.StraightShoot;
import edu.hitsz.shoot.ScatterShoot;
import edu.hitsz.shoot.CircleShoot;

import java.util.List;

import static edu.hitsz.application.ConstantDefine.WINDOW_HEIGHT;
import static edu.hitsz.application.ConstantDefine.WINDOW_WIDTH;

public class HeroAircraft extends AbstractAircraft {

    private static HeroAircraft instance = new HeroAircraft(
            WINDOW_WIDTH / 2,
            WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight(),
            0, 0, 10000, new StraightShoot()
    );

    public static HeroAircraft getInstance() {
        return instance;
    }

    private volatile boolean poweredUp = false;      // 是否处于强化状态
    private volatile int powerLevel = 0;             // 0:普通, 1:Fire, 2:SuperFire
    private volatile int powerUpRemainTime = 0;      // 剩余持续时间（ms）

    private Thread powerThread;                      // 管理强化倒计时的线程

    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp, AbstractShoot shoot) {
        super(locationX, locationY, speedX, speedY, hp, shoot);
        this.power = 30;
    }

    @Override
    public void forward() { }

    @Override
    public List<BaseBullet> shoot() {
        return shoot.shoot(this);
    }

    public void healLife(int plusHP) {
        this.hp = Math.min(this.hp + plusHP, this.maxHp);
    }

    /** 普通火力道具 */
    public synchronized void activateFire() {
        // 如果当前是SuperFire，不能被降级
        if (powerLevel == 2) {
            powerUpRemainTime = 3000;
            return;
        }

        changeShootStrategy(new ScatterShoot());
        powerLevel = 1;
        startPowerTimer();
    }

    /** 超级火力道具 */
    public synchronized void activateSuperFire() {
        changeShootStrategy(new CircleShoot());
        powerLevel = 2;
        startPowerTimer();
    }

    /** 启动或刷新倒计时线程 */
    private synchronized void startPowerTimer() {
        poweredUp = true;
        powerUpRemainTime = 3000;

        // 如果已有线程在运行，只重置计时，不重建
        if (powerThread != null && powerThread.isAlive()) {
            return;
        }

        powerThread = new Thread(() -> {
            try {
                while (powerUpRemainTime > 0) {
                    Thread.sleep(100);
                    powerUpRemainTime -= 100;
                }
            } catch (InterruptedException e) {
                // 被打断（比如游戏结束）
            } finally {
                poweredUp = false;
                powerLevel = 0;
                changeShootStrategy(new StraightShoot());
                System.out.println("火力强化结束，恢复直射！");
            }
        });
        powerThread.start();
    }

    /** 游戏结束时可调用，提前结束线程 */
    public void stopPowerUp() {
        powerUpRemainTime = 0;
        if (powerThread != null) {
            powerThread.interrupt();
        }
        poweredUp = false;
        powerLevel = 0;
        changeShootStrategy(new StraightShoot());
    }
}
