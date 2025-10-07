package edu.hitsz.aircraft;



public abstract class EnemyFactory {
    public abstract AbstractAircraft createEnemy(int x, int y, int sx, int sy,int hp);
}
