package com.nhnacademy.canongame.breakoutgame;

import com.nhnacademy.canongame.abstracts.Bounds;
import com.nhnacademy.canongame.abstracts.RectangleBounds;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.interfaces.Collidable;
import com.nhnacademy.canongame.interfaces.CollisionAction;
import com.nhnacademy.canongame.interfaces.Movable;
import com.nhnacademy.canongame.interfaces.Paintable;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;


public class Ball implements Paintable, Movable, Collidable{
    private Point center;
    private double radius;

    private Color color;
    private Vector2D velocity;

    private CollisionAction collisionAction = CollisionAction.BOUNCE; // 기본값
    private boolean destroyed = false;

    public Ball(Point center, double radius){
        if(center == null || radius <= 0){
            throw new IllegalArgumentException();
        }
        this.center = center;
        this.radius = radius;

    }

    public Ball(Point center, double radius, Color color){
        if(center == null || radius <= 0){
            throw new IllegalArgumentException();
        }
        this.center = center;
        this.radius = radius;
        this.color = color;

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

        return this.getRadius() - this.center.distanceTo(p) >= 0;
    }

    public boolean contains(double  x, double y){
        return this.contains(new Point(x,y));
    }

    public boolean isColliding(Ball other){
        if(other == null){
            return false;
        }

        return this.getRadius() + other.getRadius() >= 
                this.getCenter().distanceTo(other.getCenter());
       
    }

    @Override
    public void paint(GraphicsContext gc){
        gc.setFill(color);
        gc.fillOval(center.getX() - radius, center.getY() - radius, radius * 2, radius * 2);
    }

    @Override
    public void move(double deltaTime){
         Vector2D displacement = new Vector2D(velocity.getX() * deltaTime, velocity.getY() * deltaTime);
        this.moveTo(this.getCenter().add(displacement));
    }

    @Override
    public Vector2D getVelocity(){ return this.velocity;}

    @Override
    public void setVelocity(Vector2D velocity){
        this.velocity = velocity;
    }
    @Override
    public CollisionAction getCollisionAction() {
        return collisionAction;
    }

    @Override
    public Bounds getBounds() {
        return new RectangleBounds(
        center.getX() - radius,   
        center.getY() - radius,   
        radius * 2,               
        radius * 2                
    );
}

    @Override
    public void setCollisionAction(CollisionAction action) {
        if (action == null) {
            throw new IllegalArgumentException();
        }
        this.collisionAction = action;
    }

    public boolean isDestroyed() {
        return destroyed;
    }


    @Override
public void handleCollision(Collidable other) {
    if (other == null) {
        throw new IllegalArgumentException();
    }

    switch (other.getCollisionAction()) {
        case BOUNCE -> {
    var a = this.getBounds();
    var b = other.getBounds();

    Vector2D v = getVelocity();
    if (v == null) v = Vector2D.zero();

    double overlapLeft   = a.getMaxX() - b.getMinX();
    double overlapRight  = b.getMaxX() - a.getMinX();
    double overlapTop    = a.getMaxY() - b.getMinY();
    double overlapBottom = b.getMaxY() - a.getMinY();


    double minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                                 Math.min(overlapTop, overlapBottom));

    Point c = getCenter();
    double r = getRadius();

    if (minOverlap == overlapLeft) {
 
        setVelocity(new Vector2D(-Math.abs(v.getX()), v.getY()));
        moveTo(new Point(b.getMinX() - r, c.getY()));
    } else if (minOverlap == overlapRight) {
        setVelocity(new Vector2D(Math.abs(v.getX()), v.getY()));
        moveTo(new Point(b.getMaxX() + r, c.getY()));
    } else if (minOverlap == overlapTop) {
        setVelocity(new Vector2D(v.getX(), -Math.abs(v.getY())));
        moveTo(new Point(c.getX(), b.getMinY() - r));
    } else { 
        setVelocity(new Vector2D(v.getX(), Math.abs(v.getY())));
        moveTo(new Point(c.getX(), b.getMaxY() + r));
    }
}

        case STOP -> setVelocity(Vector2D.zero());
        case DESTROY -> this.destroyed = true;  
        case PASS, CUSTOM -> { }
    }
}


}
