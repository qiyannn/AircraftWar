package edu.hitsz.aircraft;


import edu.hitsz.shoot.AbstractShoot;

public abstract class EnemyFactory {
    public abstract AbstractAircraft createEnemy(int x, int y, int sx, int sy, int hp);
}
