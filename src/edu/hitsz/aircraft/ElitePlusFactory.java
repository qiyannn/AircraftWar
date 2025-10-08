package edu.hitsz.aircraft;

public class ElitePlusFactory  extends EnemyFactory{
        @Override
        public ElitePlus createEnemy(int x,int y,int sx,int sy,int hp){
            return new ElitePlus(x,y,sx,sy,hp);
        }
        private static ElitePlusFactory  instance = new ElitePlusFactory();

        public static ElitePlusFactory getInstance() {
            return instance;
        }
        private ElitePlusFactory(){};

    }