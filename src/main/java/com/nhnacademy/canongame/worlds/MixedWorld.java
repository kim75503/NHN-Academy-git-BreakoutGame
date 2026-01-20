package com.nhnacademy.canongame.worlds;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.MovableBall;
import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.box.Box;
import com.nhnacademy.canongame.box.MovableBox;
import com.nhnacademy.canongame.box.PaintableBox;
import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.canvas.GraphicsContext;

public class MixedWorld {
    private  List<Ball> balls = new ArrayList<>();
    private  List<Box> boxes = new ArrayList<>();

    private final double width;
    private final double height;

    public MixedWorld(double width, double height){
        if(width <= 0 || height <=0){
            throw new IllegalArgumentException();
        }
        this.width = width;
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
    
    public void add(Box box){

        if(box == null){
            throw new IllegalArgumentException();
        }

        boxes.add(box);
    }

    public List<Ball> getBalls(){return new ArrayList<>(balls);}
    public List<Box> getBoxes(){return new ArrayList<>(boxes);}

    public void update(double deltaTime) {
    // Ball 업데이트 - instanceof 체크 필요
    for (Ball ball : balls) {
        if (ball instanceof MovableBall) {
            ((MovableBall) ball).move(deltaTime);
        }
    }
    // Box 업데이트 - 또 다시 instanceof 체크
    for (Box box : boxes) {
        if (box instanceof MovableBox) {
            ((MovableBox) box).move(deltaTime);
        }
    }
}   
    public void rander (GraphicsContext gc){
        if(gc == null){
            throw new IllegalArgumentException();
        }

        gc.clearRect(0, 0, width, height);

        for(Ball ball : balls){
            if(ball instanceof PaintableBall pb){
                pb.draw(gc);
            }
        }

        for (Box box : boxes) {
        if (box instanceof PaintableBox mb) {
                mb.paint(gc);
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
