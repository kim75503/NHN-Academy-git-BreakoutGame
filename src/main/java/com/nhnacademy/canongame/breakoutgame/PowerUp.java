package com.nhnacademy.canongame.breakoutgame;

import com.nhnacademy.canongame.breakoutgame.specialeffects.PowerUpType;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.interfaces.Collidable;
import com.nhnacademy.canongame.interfaces.CollisionAction;

import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;



public class PowerUp extends Ball {

    private static final double RADIUS = 20;
    private static final double FALL_SPEED = 100; // px/sec

    private final PowerUpType type;
    private boolean collected = false;

    public PowerUp(Point center, PowerUpType type) {
        super(center, RADIUS, Color.GOLD);
        this.type = type;

        setVelocity(new Vector2D(0, FALL_SPEED));
        setCollisionAction(CollisionAction.PASS); // 중요
    }

    public PowerUpType getType() {
        return type;
    }

    public boolean isCollected() {
        return collected;
    }

    @Override
    public void handleCollision(Collidable other) {
        if (collected) return;

        if (other instanceof Paddle) {
            collected = true;
        }
    }

    @Override
    public void paint(GraphicsContext gc) {
        if (collected) return;

        Point c = getCenter();

        gc.setFill(Color.GOLD);
        gc.fillOval(c.getX() - RADIUS, c.getY() - RADIUS, RADIUS * 2, RADIUS * 2);

        gc.setFill(Color.BLACK);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.fillText(type.getSymbol(), c.getX(), c.getY());
    }
}
