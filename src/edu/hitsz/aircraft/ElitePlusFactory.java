package edu.hitsz.aircraft;

import edu.hitsz.shoot.AbstractShoot;
import edu.hitsz.shoot.CircleShoot;
import edu.hitsz.shoot.ScatterShoot;

public class ElitePlusFactory  extends EnemyFactory{
    AbstractShoot shoot = new ScatterShoot();
        @Override
        public ElitePlus createEnemy(int x, int y, int sx, int sy, int hp){
            return new ElitePlus(x,y,sx,sy,hp,shoot);
        }
        private static ElitePlusFactory  instance = new ElitePlusFactory();

        public static ElitePlusFactory getInstance() {
            return instance;
        }
        private ElitePlusFactory(){};

    }