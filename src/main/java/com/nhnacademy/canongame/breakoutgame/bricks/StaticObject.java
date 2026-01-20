package com.nhnacademy.canongame.breakoutgame.bricks;

import com.nhnacademy.canongame.abstracts.Bounds;
import com.nhnacademy.canongame.abstracts.RectangleBounds;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.interfaces.Collidable;
import com.nhnacademy.canongame.interfaces.CollisionAction;

import javafx.scene.paint.Color;
import javafx.scene.canvas.GraphicsContext;

public abstract class StaticObject implements Collidable {

    private Point position;
    private double width;
    private double height;
    private Color color;
    private Bounds bounds;

    private CollisionAction collisionAction = CollisionAction.BOUNCE;

    protected StaticObject(Point position, double width, double height, Color color) {
        if (position == null) throw new IllegalArgumentException();
        if (width <= 0 || height <= 0) throw new IllegalArgumentException();

        this.position = position;
        this.width = width;
        this.height = height;
        this.color = color;
        this.bounds = new RectangleBounds(position.getX(), position.getY(), width, height);
    }


    public Point getPosition() { return position; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public Color getColor() { return color; }

    @Override
    public Bounds getBounds() {
        return bounds;
    }

    @Override
    public CollisionAction getCollisionAction() {
        return collisionAction;
    }

    @Override
    public void setCollisionAction(CollisionAction action) {
        if (action == null) throw new IllegalArgumentException();
        this.collisionAction = action;
    }

     @Override
    public abstract void handleCollision(Collidable other);

    public void paint(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillRect(position.getX(), position.getY(), width, height);
    }
}
