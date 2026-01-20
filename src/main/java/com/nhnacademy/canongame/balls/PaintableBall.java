package com.nhnacademy.canongame.balls;

import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PaintableBall extends Ball{

    private Color color;

    public PaintableBall(Point center, double radius, Color color) {
        super(center, radius);
        if(color == null){
            throw new IllegalArgumentException();
        }
        this.color = color;
    }

    public PaintableBall(double x, double y, double radius, Color color){
        super(x,y,radius);
        if(color == null){
            throw new IllegalArgumentException();
        }
        this.color = color;
    }
    public PaintableBall(Point center, double radius){
        super(center,radius);
        this.color = Color.RED;
    }
    public PaintableBall(double x, double y, double radius){
        super(x,y,radius);
        this.color = Color.RED;
    }

    public Color getColor(){ return this.color;}

    public void setColor(Color color){ 
        if(color == null){
            throw new IllegalArgumentException();
        }
        this.color = color;
    }
    

    public void draw(GraphicsContext gc) {

    if (gc == null) {
        throw new IllegalArgumentException("GraphicsContext is null");
    }

    Point center = getCenter();
    double leftX = center.getX() - getRadius();
    double topY = center.getY() - getRadius();
    double diameter = getRadius() * 2;

    gc.setFill(this.color);
    gc.fillOval(leftX, topY, diameter, diameter);
    gc.setStroke(Color.BLACK);
    gc.strokeOval(leftX, topY, diameter, diameter);
}

    Object isColliding(PaintableBall b2) {
        throw new UnsupportedOperationException("Not supported yet.");
    }



}
