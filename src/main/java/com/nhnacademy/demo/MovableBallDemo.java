package com.nhnacademy.demo;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.MovableBall;
import com.nhnacademy.canongame.worlds.World;

import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class MovableBallDemo extends AnimationTimer {

    private World world;
    private Canvas canvas;
    private GraphicsContext gc;
    private Label fpsLabel;
    private Label ballcountL;

    private long lastUpdate = 0;
    private long lastFpsTime = 0;
    private int frameCount = 0;

    public void init(World world, Canvas canvas, Label fpsLabel, Label ballcountL) {
    this.world = world;
    this.canvas = canvas;
    this.gc = canvas.getGraphicsContext2D();
    this.fpsLabel = fpsLabel;
    this.ballcountL = ballcountL;
    }
    
    @Override
    public void handle(long now){

        if (lastUpdate == 0) {
        lastUpdate = now;
        lastFpsTime = now;
        return;
    }
        double deltaTime = (now - lastUpdate) /  1_000_000_000.0;
        lastUpdate = now;

        update(deltaTime);
        ballcountL.setText("ballcount: " + countBallsInsideView());
        render();

        frameCount++;
        if(now - lastFpsTime >= 1_000_000_000L){
            fpsLabel.setText("FPS: " + frameCount);
            frameCount = 0;
            lastFpsTime = now;
            
        }
    }

    private void update(double deltaTime){
        for(Ball b : this.world.getBalls()){
            if(b instanceof MovableBall mb ){
                mb.move(deltaTime);
            }
        }
       
    }
    

    private void render(){
        gc.clearRect(0,0, canvas.getWidth(), canvas.getHeight());
        world.draw(gc);
    }

    private int countBallsInsideView(){
        int count = 0 ;

        for(Ball b : world.getBalls()){
            double x = b.getCenter().getX();
            double y = b.getCenter().getY();
            if(x >= 0 && x<= canvas.getWidth() && y >=0 && y <= canvas.getHeight()){
                count++;
            }
        }
        return count;
    }

    public void resetTime(){
         lastUpdate = 0;
         lastFpsTime = 0;
         frameCount = 0;
    }


    

}
