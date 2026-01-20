package com.nhnacademy.canongame.abstracts;

import com.nhnacademy.canongame.configuration.Point;

public abstract class Bounds {

    public Bounds(){}

    public abstract double getMinX();
    public abstract double getMinY();
    public abstract double getMaxX();
    public abstract double getMaxY();   

    public double getWidth(){return this.getMaxX() - this.getMinX();}
    public double getHeight(){return this.getMaxY() - this.getMinY();}
    public double getCenterX(){return (this.getMaxX() + this.getMinX())/2 ;}
    public double getCenterY(){return (this.getMaxY() + this.getMinY())/2 ;}

    public boolean contains(Point point){
        if(point == null){
            throw new IllegalArgumentException();
        }
        if(this.getMaxX() >= point.getX() && this.getMinX() <= point.getX()
         && this.getMaxY() >= point.getY() && this.getMinY() <= point.getY()){
            return true; 
        }
        return false;
    }

    public boolean contains(Bounds other){
        if(other == null){
            throw new IllegalArgumentException();
        }

        return contains(new Point(other.getMaxX() , other.getMaxY())) 
        && contains(new Point(other.getMinX() , other.getMinY()));
    }

    public boolean intersects(Bounds other){
        if(other == null){
            throw new IllegalArgumentException();
        }

        return !(this.getMaxX() < other.getMinX()
              || this.getMinX() > other.getMaxX()
              || this.getMaxY() < other.getMinY()
              || this.getMinY() > other.getMaxY());
    }
    

    
    
}
