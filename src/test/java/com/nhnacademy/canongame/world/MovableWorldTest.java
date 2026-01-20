package com.nhnacademy.canongame.world;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.MovableBall;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.worlds.MovableWorld;
import com.nhnacademy.canongame.worlds.World;

import javafx.scene.paint.Color;

public class MovableWorldTest {

    @Test
    @DisplayName("상속 확인")
    void testExtends(){
        MovableWorld mw = new MovableWorld(800, 600);

        assertTrue(mw instanceof World);
    }

    @Test
    @DisplayName("생성자 정상 동작")
    void testConstructor(){
        MovableWorld mw = new MovableWorld(800, 600);

        assertEquals(mw.getWidth(), 800);
        assertEquals(mw.getHeight(), 600);
    }

    @Test
    @DisplayName("add 동작")
    void testAdd(){
        MovableWorld mw = new MovableWorld(800, 600);

        Point center = new Point(10,10);
        mw.add(new MovableBall(center,10));
        assertEquals(mw.getBallCount(), 1);
        mw.add(new MovableBall(center,10));
        assertEquals(mw.getBallCount(), 2);

    }

    @Test
    @DisplayName("update 이동/여러 공 /정적 공 무시")
    void testUpdate(){
        MovableWorld mw = new MovableWorld(800, 600);

        MovableBall mb1 = new MovableBall(new Point(10,10), 10, Color.RED,new Vector2D(60,80));
        MovableBall mb2 = new MovableBall(new Point(10,10), 10, Color.RED,new Vector2D(-60,-80));
        Ball b1 = new Ball(new Point(10, 10), 10);


        mw.add(mb1);
        mw.add(mb2);
        mw.add(b1);

        Point mb1Before = mb1.getCenter();
        Point mb2Before = mb2.getCenter();
        Point b1Before = b1.getCenter();
        
        mw.update(0.5);

         // mb1: (60,80)*0.5 = (30,40)
        assertEquals(mb1Before.getX() + 30, mb1.getCenter().getX(), 0.001);
        assertEquals(mb1Before.getY() + 40, mb1.getCenter().getY(), 0.001);

        // mb2: (-60,-80)*0.5 = (-30,-40)
        assertEquals(mb2Before.getX() - 30, mb2.getCenter().getX(), 0.001);
        assertEquals(mb2Before.getY() - 40, mb2.getCenter().getY(), 0.001);

        // 일반 Ball은 안 움직여야 함
        assertEquals(b1Before.getX(), b1.getCenter().getX(), 0.001);
        assertEquals(b1Before.getY(), b1.getCenter().getY(), 0.001);


    }


}
