package edu.hitsz.aircraft;

public class EliteFactory extends EnemyFactory {
    public EliteEnemy createEnemy(int x,int y,int sx,int sy,int hp){
        return new EliteEnemy(x,y,sx,sy,hp);
    }
    private static EliteFactory instance = new EliteFactory();

    public static EliteFactory getInstance() {
        return instance;
    }
    private EliteFactory(){};
}
