package com.nhnacademy.canongame.abstracts;

import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

public abstract class Shape {
    protected Point position;

    public Shape(Point position){
        this.position = position;
    }

    public abstract double getArea();
    public abstract double getPerimeter();

    public Point getPosition(){return this.position;}
    public void moveTo(Point newPosition){
         if(newPosition == null){
            throw new IllegalArgumentException();
        }
        this.position = newPosition;
    }

    public void moveBy(Vector2D delta){
        this.position = new Point(this.position.getX()+ delta.getX(), this.position.getY() + delta.getY());

    }
    
    public void displayInfo(){
        System.out.println("위치: " +  this.position);
        System.out.println("면적: " + this.getArea());
        System.out.println("둘레: " + this.getPerimeter());
    }


}
