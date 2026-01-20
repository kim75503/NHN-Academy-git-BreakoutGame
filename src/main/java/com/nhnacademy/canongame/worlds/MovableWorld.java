package com.nhnacademy.canongame.worlds;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.MovableBall;

public class MovableWorld extends World{
    public MovableWorld(double width, double height){
        super(width, height);
    }

    public void update(double deltaTime){
        for(Ball b : this.getBalls()){
            if(b instanceof MovableBall mb){
                mb.move(deltaTime);
            }
        }
    }
}
