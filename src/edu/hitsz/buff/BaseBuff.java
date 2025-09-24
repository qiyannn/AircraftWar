package edu.hitsz.buff;

import edu.hitsz.basic.AbstractFlyingObject;

/**
 * 所有buff的抽象父亲
 */
public abstract class BaseBuff extends AbstractFlyingObject {

    public BaseBuff(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    public abstract void BecomeEffective();
}


