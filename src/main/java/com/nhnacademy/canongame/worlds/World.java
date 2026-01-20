package com.nhnacademy.canongame.worlds;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.canvas.GraphicsContext;


public class World {
    private final double width;
    private final double height;
    private final List<Ball> balls = new ArrayList<>();


    public World (double width, double height){
        if(width <= 0 || height <= 0){
            throw new IllegalArgumentException();
        }

        this.width =width;
        this.height = height;
    }

    public void add(Ball ball){

        if(ball == null){
            throw new IllegalArgumentException();
        }

        if(!isInBounds(ball)){
            throw new IllegalArgumentException();
            
        }

        balls.add(ball);
    }

   

    public void remove(Ball ball){
        if(!balls.remove(ball)){
            throw new NoSuchElementException();
        }
    }

    public void clear() {
    balls.clear();
    }

    public List<Ball> getBalls(){return new ArrayList<>(balls);}
    public int getBallCount() {return balls.size();}
    public double getWidth() {return width;}
    public double getHeight() {return height;}


    public void draw (GraphicsContext gc){
        if(gc == null){
            throw new IllegalArgumentException();
        }

        gc.clearRect(0, 0, width, height);

        for(Ball ball : balls){
            if(ball instanceof PaintableBall pb){
                pb.draw(gc);
            }
        }
    }

    private boolean isInBounds(Ball ball) {

        Point c = ball.getCenter();
        double r = ball.getRadius();
        return c.getX() - r >= 0 
            && c.getY() - r >= 0
            && c.getX() + r <= width
            && c.getY() + r <= height;
    }

    
}
