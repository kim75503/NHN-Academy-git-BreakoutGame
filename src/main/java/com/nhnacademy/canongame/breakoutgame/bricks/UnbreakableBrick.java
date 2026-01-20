package com.nhnacademy.canongame.breakoutgame.bricks;

import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.interfaces.Collidable;

import javafx.scene.paint.Color;


    // 깨지지 않는 벽돌 (게임 벽)
public class UnbreakableBrick extends StaticObject {
    // 게임 공간의 경계를 정의
    // WallFactory로 상/좌/우 벽 생성
    
    public UnbreakableBrick(Point position, double width, double height, Color color){
        super(position, width, height, color);
    }

    @Override
    public void handleCollision(Collidable other){
        
    }


}
