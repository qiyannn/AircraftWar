package edu.hitsz.buff;

public class FireSupplyFactory extends BuffFactory{
    public FireSupplyBuff createBuff(int x,int y,int sx,int sy) {
        return new FireSupplyBuff(x,y,sx,sy);
    }

    private static FireSupplyFactory instance = new FireSupplyFactory();

    public static FireSupplyFactory getInstance() {
        return instance;
    }
    private FireSupplyFactory(){};
}
