package com.nhnacademy.canongame.configuration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.Ball;


public class BallCollisionTest {

    @Test
    @DisplayName("겹치는 공")
    void testOverlapBall(){
        Ball b1 = new Ball(10,10,10);
        Ball b2 = new Ball(10,10,10);

        assertTrue(b1.isColliding(b2));

    }


    @Test
    @DisplayName("떨어진 공")
    void testFarBall(){
        Ball b1 = new Ball(20,20,10);
        Ball b2 = new Ball(0,0,5);

        assertFalse(b1.isColliding(b2));

    }

    @Test
    @DisplayName("접하는 공")
    void testContactBall(){
        Ball b1 = new Ball(25,0,20);
        Ball b2 = new Ball(0,0,5);

        assertTrue(b1.isColliding(b2));

    }

    @Test
    @DisplayName("null 처리")
    void testNullOther(){
        Ball b1 = new Ball(25,0,20);
        Ball b2 = null;
        assertFalse(b1.isColliding(b2));

    }


    @Test
    @DisplayName("null 처리")
    void testSelfBall(){
        Ball b1 = new Ball(25,0,20);
        assertTrue(b1.isColliding(b1));

    }

    @Test
    @DisplayName("null 처리")
    void testInBall(){
        Ball b1 = new Ball(15,15,20);
        Ball b2 = new Ball(15,15,10);
        assertTrue(b1.isColliding(b2));

    }
}
