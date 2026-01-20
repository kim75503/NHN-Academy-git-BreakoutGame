package com.nhnacademy.canongame.box;

import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

import javafx.scene.paint.Color;

public class MovableBox extends Box{

    private Vector2D velocity;

    public MovableBox(Point position, double width, double height){
        super(position, width, height);
        this.velocity = new Vector2D(0,0);
    }
    public MovableBox(Point position, double width, double height, Color color){
        super(position, width, height);
        this.velocity = new Vector2D(0,0);
    }

      public MovableBox(Point position, double width, double height, Vector2D velocity){
        super(position, width, height);
        this.velocity = velocity;
    }

    

    public Vector2D getVelocity(){return this.velocity;}

    public void setVelocity(Vector2D velocity){this.velocity = velocity;}



    public void move(double deltaTime){
        Vector2D displacement = new Vector2D(velocity.getX() * deltaTime, velocity.getY() * deltaTime);
        setPosition(getPosition().add(displacement));
        
    }

    public void move(){
        move(1.0 / 60.0);
    
    }
}
