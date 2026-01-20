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

    switch (other.getCollisionAction()) {
        case BOUNCE -> {
    var a = this.getBounds();
    var b = other.getBounds();

    Vector2D v = getVelocity();
    if (v == null) v = Vector2D.zero();

    // 각 방향으로 얼마나 겹쳤는지(침투량) 계산
    double overlapLeft   = a.getMaxX() - b.getMinX(); // 오른쪽이 왼쪽 벽을 침투
    double overlapRight  = b.getMaxX() - a.getMinX();
    double overlapTop    = a.getMaxY() - b.getMinY();
    double overlapBottom = b.getMaxY() - a.getMinY();

    // 겹친 값들 중 최소를 찾아 그 축으로 튕기기
    double minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                                 Math.min(overlapTop, overlapBottom));

    Point c = getCenter();
    double r = getRadius();

    if (minOverlap == overlapLeft) {
        // 왼쪽 면에 부딪힘 -> x 반전 + 밖으로 밀기
        setVelocity(new Vector2D(-Math.abs(v.getX()), v.getY()));
        moveTo(new Point(b.getMinX() - r, c.getY()));
    } else if (minOverlap == overlapRight) {
        setVelocity(new Vector2D(Math.abs(v.getX()), v.getY()));
        moveTo(new Point(b.getMaxX() + r, c.getY()));
    } else if (minOverlap == overlapTop) {
        setVelocity(new Vector2D(v.getX(), -Math.abs(v.getY())));
        moveTo(new Point(c.getX(), b.getMinY() - r));
    } else { // overlapBottom
        setVelocity(new Vector2D(v.getX(), Math.abs(v.getY())));
        moveTo(new Point(c.getX(), b.getMaxY() + r));
    }
}

        case STOP -> setVelocity(Vector2D.zero());
        case DESTROY -> this.destroyed = true;  // destroyed 필드 있을 때
        case PASS, CUSTOM -> { }
    }
}


}
