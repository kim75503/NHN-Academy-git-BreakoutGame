package com.nhnacademy.canongame.balls;


import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

import javafx.scene.paint.Color;

public class BoundedBall extends MovableBall{
    private double minX;
    private double minY;
    private double maxX;
    private double maxY;

    public BoundedBall(Point center, double radius){
        super(center, radius);
        this.minX = -Double.MIN_VALUE;
        this.minY = -Double.MIN_VALUE;
        this.maxX = Double.MAX_VALUE;
        this.maxY = Double.MAX_VALUE;
    }

    public BoundedBall(Point center, double radius,  Color color){
        super(center, radius,color);
        this.minX = -Double.MIN_VALUE;
        this.minY = -Double.MIN_VALUE;
        this.maxX = Double.MAX_VALUE;
        this.maxY = Double.MAX_VALUE;
    }
    

    public BoundedBall(Point center, double radius, Color color, Vector2D velocity){
        super(center, radius,color,velocity);
        this.minX = -Double.MIN_VALUE;
        this.minY = -Double.MIN_VALUE;
        this.maxX = Double.MAX_VALUE;
        this.maxY = Double.MAX_VALUE;
    }
    

    public void setBounds(double minX, double minY, double maxX, double maxY){
        this.minX = this.getRadius() + minX;
        this.minY = this.getRadius() + minY;
        this.maxX =  maxX - this.getRadius();
        this.maxY =  maxY - this.getRadius();

        if(this.minX > this.maxX){
            double mid = (minX + maxX) / 2.0 ;
            this.maxX = this.maxX + mid;
        }
        if(this.minY > this.maxY){
            double mid = (minY + maxY) / 2.0;
            this.maxY = this.maxY + mid;
        }
    }

    @Override
    public void move(double deltaTime){
        super.move(deltaTime);

        Point c = this.getCenter();
        Vector2D v = this.getVelocity();

        double x = c.getX();
        double y = c.getY();

        boolean hitX = false;
        boolean hitY = false;

        if(x <= minX){
            x = minX;
            hitX = true;
        }else if(x >= maxX){
            x = maxX;
            hitX = true;
        }

        if(y <= minY){
            y = minY;
            hitY = true;
        }else if(y >= maxY){
            y = maxY;
            hitY = true;
        }

        if(hitX){
            v = new Vector2D(-v.getX(), v.getY());
        }
         if(hitY){
            v = new Vector2D(v.getX(), -v.getY());
        }
        
        if(hitX||hitY){
            this.moveTo(new Point(x, y));
            this.setVelocity(v);
        }

        
    }

}
