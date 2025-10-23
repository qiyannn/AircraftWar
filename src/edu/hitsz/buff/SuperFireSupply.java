package edu.hitsz.buff;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.MusicThread;
import edu.hitsz.shoot.CircleShoot;
import edu.hitsz.shoot.ScatterShoot;

public class SuperFireSupply extends BaseBuff{
    HeroAircraft hero = HeroAircraft.getInstance() ;
    public SuperFireSupply(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void BecomeEffective(){
        hero.changeShootStrategy(new CircleShoot());
        System.out.println("SuperFireSupply active!");
        new MusicThread("src/videos/get_supply.wav").start();
    hero.activateSuperFire();
    }
}