package edu.hitsz.buff;


import edu.hitsz.aircraft.HeroAircraft;

public class HealBuff extends BaseBuff{

    HeroAircraft hero = HeroAircraft.getInstance() ;

    public HealBuff(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void BecomeEffective() {
        hero.healLife(100);
    }
}
