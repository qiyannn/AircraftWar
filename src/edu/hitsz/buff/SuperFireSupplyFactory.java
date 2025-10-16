package edu.hitsz.buff;

public class SuperFireSupplyFactory extends BuffFactory{
    public SuperFireSupply createBuff(int x,int y,int sx,int sy) {
        return new SuperFireSupply(x,y,sx,sy);
    }

    private static SuperFireSupplyFactory instance = new SuperFireSupplyFactory();

    public static SuperFireSupplyFactory getInstance() {
        return instance;
    }
    private SuperFireSupplyFactory(){};
}
