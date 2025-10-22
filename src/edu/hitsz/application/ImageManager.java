package edu.hitsz.application;


import edu.hitsz.aircraft.*;
import edu.hitsz.buff.*;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 综合管理图片的加载，访问
 * 提供图片的静态访问方法
 *
 * @author hitsz
 */
public class ImageManager {

    /**
     * 类名-图片 映射，存储各基类的图片 <br>
     * 可使用 CLASSNAME_IMAGE_MAP.get( obj.getClass().getName() ) 获得 obj 所属基类对应的图片
     */
    private static final Map<String, BufferedImage> CLASSNAME_IMAGE_MAP = new HashMap<>();

    public static BufferedImage BACKGROUND_IMAGE;
    public static BufferedImage HERO_IMAGE;
    public static BufferedImage HERO_BULLET_IMAGE;
    public static BufferedImage ENEMY_BULLET_IMAGE;
    public static BufferedImage MOB_ENEMY_IMAGE;
    public static BufferedImage ELITE_ENEMY_IMAGE;
    public static BufferedImage HEAL_BUFF;
    public static BufferedImage BOMB_BUFF;
    public static BufferedImage FIRE_SUPPLY_BUFF;
    public static BufferedImage SUPER_FIRE_SUPPLY_BUFF;
    public static BufferedImage ELITE_PLUS_IMAGE;
    public static BufferedImage BOSS_IMAGE;

    static {
        try {

            BACKGROUND_IMAGE = ImageIO.read(new FileInputStream("src/images/bg.jpg"));

            HERO_IMAGE = ImageIO.read(new FileInputStream("src/images/hero.png"));
            MOB_ENEMY_IMAGE = ImageIO.read(new FileInputStream("src/images/mob.png"));
            HERO_BULLET_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_hero.png"));
            ENEMY_BULLET_IMAGE = ImageIO.read(new FileInputStream("src/images/bullet_enemy.png"));
            ELITE_ENEMY_IMAGE = ImageIO.read(new FileInputStream("src/images/elite.png"));
            HEAL_BUFF = ImageIO.read(new FileInputStream("src/images/prop_blood.png"));
            BOMB_BUFF = ImageIO.read(new FileInputStream("src/images/prop_bomb.png"));
            FIRE_SUPPLY_BUFF = ImageIO.read(new FileInputStream("src/images/prop_bullet.png"));
            ELITE_PLUS_IMAGE = ImageIO.read(new FileInputStream("src/images/elitePlus.png"));
            BOSS_IMAGE = ImageIO.read(new FileInputStream("src/images/boss.png"));
            SUPER_FIRE_SUPPLY_BUFF = ImageIO.read(new FileInputStream("src/images/prop_bulletPlus.png"));

            CLASSNAME_IMAGE_MAP.put(HeroAircraft.class.getName(), HERO_IMAGE);
            CLASSNAME_IMAGE_MAP.put(MobEnemy.class.getName(), MOB_ENEMY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HeroBullet.class.getName(), HERO_BULLET_IMAGE);
            CLASSNAME_IMAGE_MAP.put(EnemyBullet.class.getName(), ENEMY_BULLET_IMAGE);
            CLASSNAME_IMAGE_MAP.put(EliteEnemy.class.getName(), ELITE_ENEMY_IMAGE);
            CLASSNAME_IMAGE_MAP.put(ElitePlus.class.getName(), ELITE_PLUS_IMAGE);
            CLASSNAME_IMAGE_MAP.put(HealBuff.class.getName(),  HEAL_BUFF);
            CLASSNAME_IMAGE_MAP.put(Boss.class.getName(),  BOSS_IMAGE);
            CLASSNAME_IMAGE_MAP.put(BombBuff.class.getName(), BOMB_BUFF);
            CLASSNAME_IMAGE_MAP.put(FireSupplyBuff.class.getName(),  FIRE_SUPPLY_BUFF);
            CLASSNAME_IMAGE_MAP.put(SuperFireSupply.class.getName(),  SUPER_FIRE_SUPPLY_BUFF);
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(-1);
        }
    }
    public static void bgChange(String mode){
        if(Objects.equals(mode, "Normal")){
            try {
                BACKGROUND_IMAGE = ImageIO.read(new FileInputStream("src/images/bg2.jpg"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }else if(Objects.equals(mode, "Hard")){
            try {
                BACKGROUND_IMAGE = ImageIO.read(new FileInputStream("src/images/bg3.jpg"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
    public static BufferedImage get(String className){
        return CLASSNAME_IMAGE_MAP.get(className);
    }

    public static BufferedImage get(Object obj){
        if (obj == null){
            return null;
        }
        return get(obj.getClass().getName());
    }

}
