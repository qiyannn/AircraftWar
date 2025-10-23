package edu.hitsz.buff;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.application.MusicThread;
import edu.hitsz.shoot.ScatterShoot;

public class FireSupplyBuff extends BaseBuff{
    HeroAircraft hero = HeroAircraft.getInstance() ;
    public FireSupplyBuff(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void BecomeEffective(){

        System.out.println("FireSupply active!");
        hero.changeShootStrategy(new ScatterShoot());
        new MusicThread("src/videos/get_supply.wav").start();
    hero.activateFire();
    }
}
