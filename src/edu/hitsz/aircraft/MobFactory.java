package edu.hitsz.aircraft;



public class MobFactory extends EnemyFactory{
    @Override
    public MobEnemy createEnemy(int x,int y,int sx,int sy,int hp){
    return new MobEnemy(x,y,sx,sy,hp);
}
    private static MobFactory instance = new MobFactory();

    public static MobFactory getInstance() {
        return instance;
    }
    private MobFactory(){};

}
