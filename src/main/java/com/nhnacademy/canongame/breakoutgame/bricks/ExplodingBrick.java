package com.nhnacademy.canongame.breakoutgame.bricks;

import java.util.List;

import com.nhnacademy.canongame.breakoutgame.specialeffects.Breakable;
import com.nhnacademy.canongame.breakoutgame.specialeffects.Exploding;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.interfaces.Collidable;

import javafx.scene.paint.Color;

// 폭발 벽돌
public class ExplodingBrick extends SimpleBrick implements Exploding {
    // 파괴 시 주변 벽돌에 피해
    // ExplosionEffect 생성
    private final double radius;
    private boolean exploded = false;

    public ExplodingBrick(Point position, double width, double height, Color color, int hitPoints, int points, double radius){
        super(position, width, height, color, hitPoints, points);
        if(radius <0 ) throw new IllegalArgumentException();
        this.radius = radius;
    }

    @Override
    public void hit(){
        boolean wasDestroyed = isDestroyed();

        super.hit();
        boolean nowDestroyed = isDestroyed();

        if (!wasDestroyed && nowDestroyed) {
        }
    }

    public boolean shouldExplodeNow(){
        return isDestroyed() && !exploded;
    }

    @Override
    public void explode(List<? extends Collidable> objects){
        if(exploded) return;
        exploded = true;

        double cx = getPosition().getX() + getWidth() /2.0;
        double cy = getPosition().getY() + getHeight() /2.0;

        for(Collidable c : objects){
            if(c == this) continue;

            if(c instanceof Breakable b && !b.isDestroyed()){
            double ox = c.getBounds().getMinX() + (c.getBounds().getMaxX() - c.getBounds().getMinX()) / 2.0;
            double oy = c.getBounds().getMinY() + (c.getBounds().getMaxY() - c.getBounds().getMinY()) / 2.0;

            double dx = ox - cx;
            double dy = oy - cy;

            if(dx * dx + dy * dy <= radius *radius){
                b.hit();
            }
        }
    }
}
}
