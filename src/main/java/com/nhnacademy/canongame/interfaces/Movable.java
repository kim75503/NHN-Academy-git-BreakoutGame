package com.nhnacademy.canongame.interfaces;

import com.nhnacademy.canongame.configuration.Vector2D;

public interface Movable {
    void move(double deltaTime);
    Vector2D getVelocity();
    void setVelocity(Vector2D velocity);
}