package com.nhnacademy.canongame.breakoutgame.specialeffects;
import java.util.List;
import com.nhnacademy.canongame.interfaces.Collidable;

public interface Exploding {
    void explode(List<? extends Collidable> objects);
}
