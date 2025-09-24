package edu.hitsz.buff;

public class FireSupplyBuff extends BaseBuff{

    public FireSupplyBuff(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void BecomeEffective(){
        System.out.println("FireSupply active!");
    }
}
