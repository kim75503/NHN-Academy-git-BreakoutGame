package com.nhnacademy.canongame;


public class Ball {
    private Point center;
    private double radius;

    public Ball(Point center, double radius){
        if(center == null || radius <= 0){
            throw new IllegalArgumentException();
        }
        this.center = center;
        this.radius = radius;

    }

    public Ball(double x, double y, double radius){
        this(new Point(x,y), radius);
    }
    
    public void moveTo(Point newCenter){
        if(newCenter == null){
            throw new NullPointerException();
        }
        this.center = newCenter;
    }

    public Point getCenter(){ return this.center;}
    public double getRadius(){ return this.radius;}

    public double getArea(){ return Math.PI*radius*radius;}

    public boolean contains(Point p){
         if(p == null){
            throw new NullPointerException();
        }

         if(this.getRadius() - this.center.distanceTo(p) >= 0)  {
            return true;
         }
         return false;
    }

    public boolean contains(double  x, double y){
        return this.contains(new Point(x,y));
    }

    public boolean isColliding(Ball other){
        if(other == null){
            return false;
        }

        if( this.getRadius() + other.getRadius() >= 
        this.getCenter().distanceTo(other.getCenter())){
            return true;   
        }

        return false;
       
    }
}
