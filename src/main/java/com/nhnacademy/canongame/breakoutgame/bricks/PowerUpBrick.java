package com.nhnacademy.canongame.breakoutgame.bricks;

import java.util.Optional;

import com.nhnacademy.canongame.breakoutgame.PowerUp;
import com.nhnacademy.canongame.breakoutgame.specialeffects.PowerUpFactory;
import com.nhnacademy.canongame.breakoutgame.specialeffects.PowerUpProvider;
import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.paint.Color;

// 파워업 벽돌
public class PowerUpBrick extends SimpleBrick implements PowerUpProvider {
    // 파괴 시 파워업 드롭

    private boolean dropped = false;
    private final PowerUpFactory factory;

    public PowerUpBrick(Point position, double width, double height, Color color, int hitPoints, int points, PowerUpFactory factory){
            super(position, width, height, color, hitPoints, points);
            if(factory == null) throw new IllegalArgumentException();
            this.factory = factory;



    }

    @Override
    public Optional<PowerUp> dropPowerUp(){
        if(dropped) return Optional.empty();
        if(!isDestroyed()) return Optional.empty();

        dropped = true;

        double cx = getPosition().getX() + getWidth() / 2;
        double cy = getPosition().getY() + getHeight() / 2;

        return Optional.of(factory.create(new Point(cx, cy)));
    }

}

