package edu.hitsz.buff;


import edu.hitsz.aircraft.HeroAircraft;

public class HealBuff extends BaseBuff{

    HeroAircraft hero ;

    public HealBuff(int locationX, int locationY, int speedX, int speedY, HeroAircraft hero) {
        super(locationX, locationY, speedX, speedY);
        this.hero = hero;
    }

    @Override
    public void BecomeEffective() {
        hero.healLife(100);
    }
}
