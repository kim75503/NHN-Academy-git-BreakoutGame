package com.nhnacademy.canongame.balls;

import com.nhnacademy.canongame.abstracts.Bounds;
import com.nhnacademy.canongame.abstracts.RectangleBounds;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.interfaces.Collidable;
import com.nhnacademy.canongame.interfaces.Movable;
import com.nhnacademy.canongame.interfaces.Paintable;
import com.nhnacademy.canongame.interfaces.CollisionAction;

import javafx.scene.paint.Color;
import javafx.scene.canvas.GraphicsContext;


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
        center.getX() - radius,   // minX
        center.getY() - radius,   // minY
        radius * 2,               // width
        radius * 2                // height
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

    switch (collisionAction) {
        case BOUNCE -> {
            // other가 Box(벽)일 때 반사
            // Bounds 중심 비교로 충돌 방향 판정
            double dx = this.getBounds().getCenterX() - other.getBounds().getCenterX();
            double dy = this.getBounds().getCenterY() - other.getBounds().getCenterY();

            Vector2D v = getVelocity();
            if (v == null) v = Vector2D.zero();

            // 어느 축으로 더 많이 겹쳤는지(대략) 판단
            if (Math.abs(dx) > Math.abs(dy)) {
                // 좌/우 충돌 -> x 반전
                setVelocity(new Vector2D(-v.getX(), v.getY()));
            } else {
                // 상/하 충돌 -> y 반전
                setVelocity(new Vector2D(v.getX(), -v.getY()));
            }
        }
        case STOP -> setVelocity(Vector2D.zero());
        case DESTROY -> this.destroyed = true;  // destroyed 필드 있을 때
        case PASS, CUSTOM -> { }
    }
}
}
