package com.nhnacademy.canongame.breakoutgame;

import com.nhnacademy.canongame.box.Box;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

import javafx.scene.paint.Color;

public class Paddle extends Box {


    private double speed;
    private double targetX;
    private final double baseWidth;

    public Paddle(double x, double y, double width, double height, double speed, Color color){
        super(new Point(x,y),  width,  height, color);
        
        if(width <= 0 || height <= 0) throw new IllegalArgumentException();
        if(speed < 0) throw new IllegalArgumentException();
        this.speed = speed;
        this.targetX = x;
         this.baseWidth = width; 
    }

public void resetSize() {
    // 중심 유지하면서 기본 폭으로
    double oldWidth = getWidth();
    setWidth(baseWidth);
    double x = getPosition().getX();
    setPosition(new Point(x + (oldWidth - baseWidth) / 2.0, getPosition().getY()));
}


    public void moveTo(double x, double y) {
    setPosition(new Point(x, y)); 
}

    

    public void setTargetX(double mouseX){
        this.targetX = mouseX - getWidth() / 2.0;
    }

    public void update(){
        double x = getPosition().getX();
        double y = getPosition().getY();

        double centerX = x + getWidth() / 2.0;
        double targetCenterX = targetX + getWidth() / 2.0;

        double diff = targetCenterX - centerX;
        double dx = diff * 0.1;

        dx = clamp(dx, -speed, speed);
        setPosition(new Point(x + dx, y));

    }

    public void expand(double factor){
        if (factor <= 0) throw new IllegalArgumentException();
         double oldWidth = getWidth();
        double newWidth = oldWidth * factor;

        double x = getPosition().getX();
        setWidth(newWidth);
        setPosition(new Point(x + (newWidth - oldWidth) / 2, getPosition().getY()));
    }

    public void shrink(double factor){
        if (factor <= 0) throw new IllegalArgumentException();
        double oldWidth = getWidth();
        double newWidth = oldWidth / factor;

        double x = getPosition().getX();
        setWidth(newWidth);
        setPosition(new Point(x + (newWidth - oldWidth) / 2, getPosition().getY()));
    }
    
    public double computeBounceAngle(double ballCenterX){
        double paddleX = getPosition().getX();
        double hitPos = (ballCenterX - paddleX) / getWidth();
        hitPos = clamp(hitPos, 0.0, 1.0);

        return (hitPos -0.5) * (Math.PI / 3.0);
    }

    public void applyBounceToBall(Ball ball, double ballspeed){
        double angle = computeBounceAngle(ball.getCenter().getX());

        double vx = ballspeed * Math.sin(angle);
        double vy = -Math.abs(ballspeed * Math.cos(angle));

        ball.setVelocity(new Vector2D(vx, vy));
    }
    private static double clamp(double v, double min, double max){
        return Math.max(min, Math.min(max, v));
    }
}
