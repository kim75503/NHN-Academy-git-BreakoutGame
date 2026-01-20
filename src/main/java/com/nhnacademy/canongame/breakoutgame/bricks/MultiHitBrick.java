package com.nhnacademy.canongame.breakoutgame.bricks;

import com.nhnacademy.canongame.breakoutgame.specialeffects.MultiHit;
import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

// 다중 타격 벽돌
public class MultiHitBrick extends SimpleBrick implements MultiHit {
    // 여러 번 타격해야 깨지는 벽돌
    // DamageState로 시각적 피드백

    private final int maxHitPoints;
    public MultiHitBrick(Point position, double width, double height, Color color, int hitPoints, int points){
        super(position, width, height, color, hitPoints, points);
        this.maxHitPoints = hitPoints;
    }

    @Override
    public int getHitPoints(){
        return super.getHitPoints();
    }

    @Override
    public int getMaxHitPoints(){
        return maxHitPoints;
    }

    @Override
    public void paint(GraphicsContext gc){
        if(isDestroyed())  return ;
        double x = getPosition().getX();
        double y = getPosition().getY();
        double w = getWidth();
        double h = getHeight();

        int hp = getHitPoints();
        int max = getMaxHitPoints();

        double ratio = (max == 0) ? 0.0 : (double) hp / (double) max;

        Color base = getColor();
        Color body = base;

        if(ratio < 0.75) body = body.darker();
        if(ratio < 0.50) body = body.darker();
        if(ratio < 0.25) body = body.darker();

        gc.setFill(body.darker());
        gc.fillRect(x + 2, y + 2, w, h);
        
        gc.setFill(body);
        gc.fillRect(x, y, w, h);

        int cracks = 0;
        if (hp < max) cracks = 1;
        if (hp <= (int)Math.ceil(max * 0.66)) cracks = 2;
        if (hp <= (int)Math.ceil(max * 0.33)) cracks = 3;

        if(cracks > 0){
            gc.setStroke(Color.BLACK);

            gc.strokeLine(x + 5, y + h /2, x + w -5, y +h /2);

            if(cracks >= 2){
                gc.strokeLine(x +8, y + h *0.3, x + w - 8, y +h  *0.4);
            }

            if (cracks >= 3) {
            gc.strokeLine(x + 8, y + h * 0.70, x + w - 8, y + h * 0.60);
            }   
        }
    }
}
