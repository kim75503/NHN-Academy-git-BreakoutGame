package com.nhnacademy.canongame.interfaces;

import com.nhnacademy.canongame.abstracts.Bounds;

public interface Boundable {
    Bounds getBounds();
    default boolean isColliding(Boundable other) {
        return this.getBounds().intersects(other.getBounds());
    }
}
