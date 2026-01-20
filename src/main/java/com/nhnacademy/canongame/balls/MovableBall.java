package com.nhnacademy.canongame.balls;

import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

import javafx.scene.paint.Color;

public class MovableBall extends PaintableBall{

    private Vector2D velocity;


    public MovableBall(Point center, double radius  ){
        super(center, radius, Color.RED);
        this.velocity = new Vector2D(0,0);
    }

    public MovableBall(Point center, double radius, Color color){
        super(center, radius, color);
        this.velocity = new Vector2D(0,0);
    }

    public MovableBall(Point center, double radius, Color color, Vector2D velocity){
        super(center, radius, color);
        if(velocity == null){
            throw new IllegalArgumentException();
        }
        this.velocity = velocity;
    }

    public Vector2D getVelocity(){return this.velocity;}

    public void setVelocity(Vector2D velocity){this.velocity = velocity;}



    public void move(double deltaTime){
        Vector2D displacement = new Vector2D(velocity.getX() * deltaTime, velocity.getY() * deltaTime);
        this.moveTo(this.getCenter().add(displacement));
        

    }

    public void move(){
        move(1.0 / 60.0);
    
    }
}
