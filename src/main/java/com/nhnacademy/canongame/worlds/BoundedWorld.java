package com.nhnacademy.canongame.worlds;


import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.BoundedBall;
import com.nhnacademy.canongame.configuration.BallCollision;
import com.nhnacademy.canongame.configuration.CollisionDetector;
import com.nhnacademy.canongame.configuration.Point;

public class BoundedWorld extends MovableWorld {

    public BoundedWorld(double width, double height){
        super(width, height);
    }

    @Override
    public void add(Ball ball){   
        if (ball instanceof BoundedBall bb) {
        double r = bb.getRadius();
        Point c = bb.getCenter();

        double x = Math.max(r, Math.min(getWidth() - r, c.getX()));
        double y = Math.max(r, Math.min(getHeight() - r, c.getY()));
        bb.moveTo(new Point(x, y));
    }
 
        super.add(ball);
        if(ball instanceof BoundedBall bb){
            bb.setBounds(0, 0, this.getWidth(), this.getHeight());
        }
    }

    @Override
    public void update(double deltaTime){
        super.update(deltaTime);
        for(Ball b : this.getBalls()){
            if(b instanceof BoundedBall bb){
                CollisionDetector.WallCollision col = 
                        CollisionDetector.checkWallCollision(bb, 0, 0, this.getWidth(), this.getHeight());
            
                if(col != null){
                    CollisionDetector.resolveWallCollision(bb, col);
                }
            
            }
        }

        for(int i = 0 ; i < this.getBallCount(); i++){
            if(!(this.getBalls().get(i) instanceof BoundedBall b1)) continue;

            for(int j = i +1 ; j < this.getBallCount(); j++){
                if(!(this.getBalls().get(j) instanceof BoundedBall b2)) continue;

                if(BallCollision.areColliding(b1, b2)){
                    BallCollision.separateBalls(b1, b2);
                    BallCollision.resolveElasticCollision(b1, b2);
                }
            }
        }

        
    }
}
