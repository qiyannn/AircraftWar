package edu.hitsz.aircraft;

import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static edu.hitsz.ConstantDefine.WINDOW_HEIGHT;
import static edu.hitsz.ConstantDefine.WINDOW_WIDTH;
import static org.junit.jupiter.api.Assertions.*;

class HeroAircraftTest {
    private HeroAircraft hero;

    @BeforeEach
    void setUp() {
        hero = HeroAircraft.getInstance();
        hero.hp = 1000; // 直接设置hp
    }

    @Test
    void testGetInstance() {
        HeroAircraft instance1 = HeroAircraft.getInstance();
        HeroAircraft instance2 = HeroAircraft.getInstance();
        assertSame(instance1, instance2);
        assertEquals(WINDOW_WIDTH / 2, hero.getLocationX());
        assertEquals(WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight(), hero.getLocationY());
        assertEquals(1000, hero.getHp());
    }

    @Test
    void testShoot() {
        List<BaseBullet> bullets = hero.shoot();
        assertEquals(1, bullets.size());
        BaseBullet bullet = bullets.get(0);
        assertEquals(hero.getLocationX(), bullet.getLocationX(), 20);
        assertEquals(hero.getLocationY() - 2, bullet.getLocationY());
        assertEquals(-5, bullet.getSpeedY());
        assertEquals(30, bullet.getPower());
    }

    @Test
    void testHealLife() {
        hero.decreaseHp(200);
        assertEquals(800, hero.getHp());
        hero.healLife(100);
        assertEquals(900, hero.getHp());
        hero.healLife(100);
        assertEquals(1000, hero.getHp());
        hero.healLife(100);
        assertEquals(1000, hero.getHp());
        hero.hp = 999;
        hero.healLife(2);
        assertEquals(1000, hero.getHp());
    }


}