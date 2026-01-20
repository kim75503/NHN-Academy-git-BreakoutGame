package com.nhnacademy.canongame.breakoutgame.specialeffects;

import java.util.Optional;

import com.nhnacademy.canongame.breakoutgame.PowerUp;

public interface PowerUpProvider {
    Optional<PowerUp> dropPowerUp();
}  
