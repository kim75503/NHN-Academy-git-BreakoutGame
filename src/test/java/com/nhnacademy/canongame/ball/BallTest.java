package com.nhnacademy.canongame.ball;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.configuration.Point;

public class BallTest {

    @Test
    @DisplayName("생성자 정상 동작")
    void testConstructor(){
        new Ball(new Point(10,10), 10   );

        assertDoesNotThrow(()->{
            new Ball(new Point(10,10), 10);
        });

        Ball ball = new Ball(new Point(100, 200), 30);
        assertEquals(100, ball.getCenter().getX());
        assertEquals(200, ball.getCenter().getY());
        assertEquals(30, ball.getRadius());
    }

    @Test
    @DisplayName("편의 생성자")
    void testEzConstructor(){
        new Ball(10,10,10);

         assertDoesNotThrow(()->{
            new Ball(10,10, 10);
        });
    }


    @Test
    @DisplayName("반지름 유효성")
    void testIllegalArgumentException(){
        Point center = new Point(0,0);

        assertThrows( IllegalArgumentException.class, ()->{
            new Ball(center, -1);
        });
    }

    @Test
    @DisplayName("null 체크")
    void testNullCheck(){

        Point center = null;

        assertThrows(IllegalArgumentException.class, ()->{
            new Ball(center, 3);
        });
    }

    @Test
    @DisplayName("moveTo 동작")
    void testMoveTo(){
        Ball b1 = new Ball(10,10,10);
        Point newCenter = new Point(0,0);

        b1.moveTo(newCenter);

        assertEquals( b1.getCenter(), newCenter);
        
    }
    @Test
    @DisplayName("moveTo null")
    void testMoveToNull(){
        Ball b1 = new Ball(10,10,10);
        Point newCenter = null;

        

                assertThrows(NullPointerException.class, ()->{
            b1.moveTo(newCenter);
    });

    }

    @Test
    @DisplayName("contains 내부,외부, 경계 점")
    void testContainPoint(){

    Ball b1 = new Ball(10,10, 10);

    assertTrue(b1.contains(new Point(15, 10)));
    assertTrue(b1.contains(new Point(20, 10)));
    assertFalse(b1.contains(new Point(100, 100)));
    }

    @Test
    @DisplayName("getArea계산")
    void testGetArea(){
        Ball b1 = new Ball(10,10, 10);

        double b1Area = b1.getArea();

        assertEquals(b1Area, Math.PI*10*10);
    }
}
