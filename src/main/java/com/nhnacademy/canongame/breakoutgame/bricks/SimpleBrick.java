package com.nhnacademy.canongame.breakoutgame.bricks;

import com.nhnacademy.canongame.breakoutgame.Ball;
import com.nhnacademy.canongame.breakoutgame.specialeffects.Breakable;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.interfaces.Collidable;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SimpleBrick extends StaticObject implements Breakable{

    private int hitPoints;
    private boolean destroyed = false;
    
    private final int maxHitPoints;
    private final int points;

    public SimpleBrick(Point position, double width, double height, Color color, int hitPoints, int points){
        super(position, width, height, color);

        if(hitPoints <= 0) throw new IllegalArgumentException();

        this.hitPoints = hitPoints;
        this.maxHitPoints = hitPoints;
        this.points = points;

    }
    @Override
    public void paint(GraphicsContext gc){
        if(destroyed)  return ;
        double x = getPosition().getX();
        double y = getPosition().getY();
        double w = getWidth();
        double h = getHeight();

        gc.setFill(getColor().darker());
        gc.fillRect(x + 2, y + 2, w, h);
        
        gc.setFill(getColor());
        gc.fillRect(x, y, w, h);

        if(hitPoints < maxHitPoints){
            gc.setStroke(Color.BLACK);
            gc.strokeLine(x + 5, y + h/ 2, x + w - 5, y + h / 2);
        }
    }


    @Override
   public void hit() {
    if (destroyed) return;   // 추가
    hitPoints--;
    if (hitPoints <= 0) destroyed = true;
    }

    @Override
    public boolean isDestroyed(){
        return destroyed;
    }

      public int getPoints() {
        return points;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    @Override
    public void handleCollision(Collidable other) {
    if (destroyed) return;
    if (other instanceof Ball) {
        hit();
    }
}

}
