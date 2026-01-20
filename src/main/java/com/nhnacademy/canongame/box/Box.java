package com.nhnacademy.canongame.box;

import com.nhnacademy.canongame.abstracts.RectangleBounds;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.interfaces.Collidable;
import com.nhnacademy.canongame.interfaces.CollisionAction;
import com.nhnacademy.canongame.interfaces.Movable;
import com.nhnacademy.canongame.interfaces.Paintable;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Box implements Paintable , Movable,Collidable {
    private Point position;
    private double width;
    private double height;

    private Color color;
    private Vector2D velocity;
    private CollisionAction collisionAction = CollisionAction.PASS;

    public Box(Point position, double width, double height){
        if(position == null || width <= 0 || height <= 0){
            throw new IllegalArgumentException();            
        }

        this.position = position;
        this.width = width;
        this.height = height;
        // 안전 초기화 (추천)
        this.color = Color.GRAY;
        this.velocity = Vector2D.zero();
    }

    public Box(Point position, double width, double height, Color color){
        if(position == null || width <= 0 || height <= 0){
            throw new IllegalArgumentException();            
        }

        this.position = position;
        this.width = width;
        this.height = height;
        this.color = color;
        // 안전 초기화 (추천)
        this.color = Color.GRAY;
        this.velocity = Vector2D.zero();
    }

    public Box(double x, double y, double width, double height){
        if( width <= 0 || height <= 0){
            throw new IllegalArgumentException();            
        }

        this.position = new Point (x,y);
        this.width = width;
        this.height = height;
        // 안전 초기화 (추천)
        this.color = Color.GRAY;
        this.velocity = Vector2D.zero();
    }


    public void setPosition(Point position){
        if(position == null){
            throw new IllegalArgumentException();            
        }
        this.position = position;
    }
    public double getMinX() { return position.getX(); }
    public double getMinY() { return position.getY(); }
    public double getMaxX() { return position.getX() + width; }
    public double getMaxY() { return position.getY() + height; }
    public double getCenterX() { return position.getX() + width / 2.0; }
    public double getCenterY() { return position.getY() + height / 2.0; }


    public Point getPosition(){return this.position;}
    public double getWidth(){return this.width;}
    public double getHeight(){return this.height;}

    

    public void setWidth(double width){ 
        if(width <= 0){
            throw new IllegalArgumentException();      
        }
        this.width = width;
    }
    public void setHeight(double height){ 
        if(height <= 0){
            throw new IllegalArgumentException();      
        }
        this.height = height;
    }


    public boolean contains(Point point){
        if(point == null){
            throw new IllegalArgumentException();
        }
       return this.position.getX() <= point.getX()
           && this.position.getX() + this.getWidth() >= point.getX()
           && this.position.getY() <= point.getY()
           && this.position.getY() + this.getHeight() >= point.getY();
    }

    @Override
    public RectangleBounds getBounds(){
        double minX = position.getX();
        double minY = position.getY();

        return new RectangleBounds(minX, minY, width, height);
    }

    @Override
    public void paint(GraphicsContext gc) {
    gc.setFill(color);
    gc.fillRect(position.getX(), position.getY(), width, height);
}
    @Override
    public void move(double deltaTime){
        Vector2D displacement = new Vector2D(velocity.getX() * deltaTime, velocity.getY() * deltaTime);
        setPosition(getPosition().add(displacement));
    }
    @Override
    public Vector2D getVelocity(){return this.velocity;}

    @Override
    public void setVelocity(Vector2D velocity){this.velocity = velocity;}
    
    @Override
public CollisionAction getCollisionAction() {
    return collisionAction;
}

@Override
public void setCollisionAction(CollisionAction action) {
    if (action == null) {
        throw new IllegalArgumentException();
    }
    this.collisionAction = action;
}

@Override
public void handleCollision(Collidable other) {
    // Box(벽)는 보통 아무 것도 안 함
    // 반사/파괴는 충돌한 객체(Ball)가 처리
}
}
