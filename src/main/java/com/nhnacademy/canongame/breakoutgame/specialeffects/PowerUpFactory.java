package com.nhnacademy.canongame.breakoutgame.specialeffects;

import com.nhnacademy.canongame.breakoutgame.PowerUp;
import com.nhnacademy.canongame.configuration.Point;

public interface PowerUpFactory {
    PowerUp create(Point center);
}
