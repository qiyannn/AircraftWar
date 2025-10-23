package edu.hitsz.application;

import edu.hitsz.AddRecordComfirm;
import edu.hitsz.RecordTable;
import edu.hitsz.aircraft.*;
import edu.hitsz.buff.*;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.data.Record;
import edu.hitsz.data.RecordDao;
import edu.hitsz.data.RecordDaoImpl;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;

import static edu.hitsz.application.ConstantDefine.WINDOW_HEIGHT;
import static edu.hitsz.application.ConstantDefine.WINDOW_WIDTH;

/**
 * 游戏主面板，游戏启动
 *
 * @author hitsz
 */
public class Game extends JPanel {

    private int backGroundTop = 0;
    String mode = null;
    MusicThread bgm = new MusicThread("src/videos/bgm.wav");
    MusicThread boss_bgm = new MusicThread("src/videos/bgm_boss.wav");
    /**
     * Scheduled 线程池，用于任务调度
     */
    private final ScheduledExecutorService executorService;

    /**
     * 时间间隔(ms)，控制刷新频率
     */
    private int timeInterval = 40;
    private final HealFactory healFactory;
    private final BombFactory bombFactory;
    private final FireSupplyFactory fireSupplyFactory;
    private final SuperFireSupplyFactory superFireSupplyFactory;
    private final MobFactory mobFactory;
    private final ElitePlusFactory elitePlusFactory;
    private final BossFactory bossFactory;
    private final EliteFactory eliteFactory;
    private final HeroAircraft heroAircraft;
    private final List<AbstractAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
    private final List<BaseBuff> buffs;


    RecordDao recordDao = new RecordDaoImpl();
    /**
     * 屏幕中出现的敌机最大数量
     */
    private int enemyMaxNumber = 5;

    /**
     * 当前得分
     */
    private int score = 0;
    /**
     * 当前时刻
     */
    private int time = 0;
    private boolean bossFlag = false;
    /**
     * 周期（ms)
     * 指示子弹的发射、敌机的产生频率
     */
    private int cycleDuration = 600;
    private int cycleTime = 0;

    private int bossCreateScore =0;

    /**
     * 游戏结束标志
     */
    private boolean gameOverFlag = false;

    public Game(String mode) {
        heroAircraft = HeroAircraft.getInstance();
        fireSupplyFactory = FireSupplyFactory.getInstance();
        bombFactory = BombFactory.getInstance();
        healFactory = HealFactory.getInstance();
        eliteFactory = EliteFactory.getInstance();
        mobFactory = MobFactory.getInstance();
        bossFactory = BossFactory.getInstance();
        elitePlusFactory = ElitePlusFactory.getInstance();
        superFireSupplyFactory = SuperFireSupplyFactory.getInstance();
        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        buffs = new LinkedList<>();
        this.mode = mode;
        ImageManager.bgChange(mode);
        try {recordDao.loadRecordsFromFile();} catch (IOException e) {
            throw new RuntimeException(e);
        }

        /**
         * Scheduled 线程池，用于定时任务调度
         * 关于alibaba code guide：可命名的 ThreadFactory 一般需要第三方包
         * apache 第三方库： org.apache.commons.lang3.concurrent.BasicThreadFactory
         */
        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        //启动英雄机鼠标监听
        new HeroController(this, heroAircraft);

    }

    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public void action() {

                bgm.setLoop(true);
                bgm.start();

        // 定时任务：绘制、对象产生、碰撞判定、击毁及结束判定
        Runnable task = () -> {

            time += timeInterval;


            // 周期性执行（控制频率）
            if (timeCountAndNewCycleJudge()) {
                System.out.println(time);
                // 新敌机产生

                //超级精英产生
                if(time%1000==0){
                    enemyAircrafts.add(elitePlusFactory.createEnemy((int) (Math.random() * (WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                            (int) (Math.random() * WINDOW_HEIGHT * 0.05),
                            2,
                            5,
                            60));
                }
                //Boss产生
                if(this.bossCreateScore > 300  && this.score!=0 && !bossFlag){//代改，判断条件很粗糙
                    bossCreateScore -=300;
                    enemyAircrafts.add(bossFactory.createEnemy((int) (Math.random() * (WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                            (int) (Math.random() * WINDOW_HEIGHT * 0.05),
                            1,
                            0,
                            150));
                    bossFlag = true;
                    bgm.stopMusic();
                    boss_bgm = new MusicThread("src/videos/bgm_boss.wav");
                    boss_bgm.setLoop(true);
                    boss_bgm.start();
                }

                if (enemyAircrafts.size() < enemyMaxNumber) {
                    if(Math.random()>0.7){
                        enemyAircrafts.add(eliteFactory.createEnemy((int) (Math.random() * (WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                                (int) (Math.random() * WINDOW_HEIGHT * 0.05),
                                0,
                                10,
                                60));
                    }else {
                        enemyAircrafts.add(mobFactory.createEnemy(
                                (int) (Math.random() * (WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
                                (int) (Math.random() * WINDOW_HEIGHT * 0.05),
                                0,
                                10,
                                30
                        ));
                    }
                }
                // 飞机射出子弹
                shootAction();
            }

            // 子弹移动
            bulletsMoveAction();

            buffsMoveAction();
            // 飞机移动
            aircraftsMoveAction();

            // 撞击检测
            crashCheckAction();

            // 后处理
            postProcessAction();

            //每个时刻重绘界面
            repaint();

            // 游戏结束检查英雄机是否存活
            if (heroAircraft.getHp() <= 0) {
                // 游戏结束
                executorService.shutdown();
                gameOverFlag = true;
                System.out.println("Game Over!");
                new MusicThread("src/videos/game_over.wav").start();
                bgm.stopMusic();
                boss_bgm.stopMusic();
                Record record = new Record(score,null,1, LocalDateTime.now());
                //recordDao.doAdd(record);
               // recordDao.updateRanks();


                try {
                    recordDao.printRecordsToFile();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                recordDao.printRecordsToTerminal();

                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();


                RecordTable scoreTableFrame = null;
                try {
                    scoreTableFrame = new RecordTable("ScoreTable", mode);
                    scoreTableFrame.setContentPane(scoreTableFrame.RecordTable);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                scoreTableFrame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
                scoreTableFrame.setResizable(false);
                scoreTableFrame.setBounds(((int) screenSize.getWidth() - WINDOW_WIDTH) / 2, 0,
                        WINDOW_WIDTH, WINDOW_HEIGHT);
                scoreTableFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                scoreTableFrame.setVisible(true);


                AddRecordComfirm addFrame = new AddRecordComfirm(record,scoreTableFrame);

                addFrame.setName("请选择其中一项：");
                // 设置窗口大小（缩小一点）

                addFrame.setSize((int) (WINDOW_WIDTH * 0.8), WINDOW_HEIGHT / 4);

                // 不允许用户调整大小
                addFrame.setResizable(false);

                // 窗口居中
                addFrame.setLocationRelativeTo(null);
                addFrame.setJMenuBar(null);
                addFrame.setVisible(true);
                addFrame.setContentPane(addFrame.AddRecordComfirm);

            }

        };

        /**
         * 以固定延迟时间进行执行
         * 本次任务执行完成后，需要延迟设定的延迟时间，才会执行新的任务
         */
        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);

    }

    //***********************
    //      Action 各部分
    //***********************

    private boolean timeCountAndNewCycleJudge() {
        cycleTime += timeInterval;
        if (cycleTime >= cycleDuration) {
            // 跨越到新的周期
            cycleTime %= cycleDuration;
            return true;
        } else {
            return false;
        }
    }

    private void shootAction() {
        for(AbstractAircraft enemy : enemyAircrafts) {
            enemyBullets.addAll(enemy.shoot());
        }
        // 英雄射击
        heroBullets.addAll(heroAircraft.shoot());
    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }
    }

    private void buffsMoveAction() {
        for (BaseBuff buff : buffs) {
            buff.forward();
        }
    }


    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    private void crashCheckAction() {
        //  敌机子弹攻击英雄
        for (BaseBullet bullet : enemyBullets) {
            if (bullet.notValid()) {
                continue;
            }

            if (heroAircraft.crash(bullet)) {
                // 敌机撞击到英雄机子弹
                // 敌机损失一定生命值

                heroAircraft.decreaseHp(bullet.getPower());
                bullet.vanish();
            }
        }

        // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    enemyAircraft.decreaseHp(bullet.getPower());
                    new MusicThread("src/videos/bullet_hit.wav").start();
                    bullet.vanish();
                    if (enemyAircraft.notValid()) {
                        if(enemyAircraft instanceof Boss){
                            boss_bgm.stopMusic();
                            bgm = new MusicThread("src/videos/bgm.wav");
                            bgm.setLoop(true);
                            bgm.start();

                            score += 50;
                            bossCreateScore +=50;
                            bossFlag = false;
                            for(int i = -1;i<2;i++){
                                randomCreateOneBuff(enemyAircraft.getLocationX()+100*i, enemyAircraft.getLocationY(), 0, 5);

                            }
                        }
                        else if (enemyAircraft instanceof ElitePlus){
                            score += 30;
                            bossCreateScore +=30;
                            randomCreateOneBuff(enemyAircraft.getLocationX(), enemyAircraft.getLocationY(), 0, enemyAircraft.getSpeedY());

                            }

                        else if (enemyAircraft instanceof EliteEnemy) {
                            // elite enemy 获得分数，产生道具补给
                            score += 20;
                            bossCreateScore +=20;

                            randomCreateOneBuff(enemyAircraft.getLocationX(), enemyAircraft.getLocationY(), 0, enemyAircraft.getSpeedY());


                        }else {
                                score += 10;
                            bossCreateScore +=10;
                            }

                    }
                    // 英雄机 与 敌机 相撞，均损毁
                    if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                        enemyAircraft.vanish();
                        heroAircraft.decreaseHp(Integer.MAX_VALUE);
                    }
                }
            }


        }

        // 我方获得道具，道具生效
        for (BaseBuff buff : buffs) {
            if (buff.notValid()) {
                continue;
            }

            if (heroAircraft.crash(buff)) {

                buff.BecomeEffective();
                buff.vanish();
            }
        }

    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * <p>
     * 无效的原因可能是撞击或者飞出边界
     */
    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
        buffs.removeIf(AbstractFlyingObject::notValid);
    }


    //***********************
    //      Paint 各部分
    //***********************

    /**
     * 重写paint方法
     * 通过重复调用paint方法，实现游戏动画
     *
     * @param  g
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 绘制背景,图片滚动
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop - WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);

        paintImageWithPositionRevised(g, enemyAircrafts);
        paintImageWithPositionRevised(g, buffs);
        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }

    private void randomCreateOneBuff(int x,int y,int sx,int sy){
        double rand = Math.random();

        if (rand > 0.1) {
            if (rand > 0.8) {
                buffs.add(bombFactory.createBuff(x,y,sx,sy));

            } else if (rand > 0.6) {
                buffs.add(healFactory.createBuff(x,y,sx,sy));
            } else if(rand >0.4){
                buffs.add(fireSupplyFactory.createBuff(x,y,sx,sy));
            }
            else{
                buffs.add(superFireSupplyFactory.createBuff(x,y,sx,sy));
            }
        }

    }

}
