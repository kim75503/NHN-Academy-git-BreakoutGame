package com.nhnacademy.canongame.box;

import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PaintableBox extends Box{
    private Color color;

    public PaintableBox(Point position, double width, double height,Color color){
        super(position, width, height);
        if(color == null){
            throw new IllegalArgumentException();
        }
        this.color = color;
    }

    public PaintableBox(Point position, double width, double height){
        super(position, width, height);
        this.color = Color.RED;
    }

    public PaintableBox(double x, double y, double width, double height){
        super(x,y, width, height);
        this.color = Color.RED;
    }

    public PaintableBox(double x, double y, double width, double height,Color color){
        super(x,y, width, height);
        if(color == null){
            throw new IllegalArgumentException();
        }
        this.color = color;
    }

    public Color getColor(){ return this.color;}

    public void setColor(Color color){ 
        if(color == null){
            throw new IllegalArgumentException();
        }
        this.color = color;
    }
    

    @Override
    public void paint(GraphicsContext gc) {

    if (gc == null) {
        throw new IllegalArgumentException("GraphicsContext is null");
    }

        double x = super.getPosition().getX();
        double y = super.getPosition().getY();
        double w = super.getWidth();
        double h = super.getHeight();

    gc.setFill(this.color);
    gc.fillRect(x, y, w, h);
    gc.setStroke(Color.BLACK);
    gc.strokeOval(x, y, w, h);
}


}
