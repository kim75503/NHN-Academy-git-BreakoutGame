package com.nhnacademy.canongame.ball;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.BoundedBall;
import com.nhnacademy.canongame.balls.MovableBall;
import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.worlds.BoundedWorld;

import javafx.scene.paint.Color;

public class BoundedBallTest {

    private BoundedBall ball;
    private BoundedWorld world;

    @BeforeEach
    public void setUP(){
        ball = new BoundedBall(new Point(100, 100), 20 , Color.RED);
        world = new BoundedWorld(800, 600);
        world.add(ball);
    }

    @Test
    void testBoundedBallCreation(){

        Point center = ball.getCenter();
        assertEquals(100, center.getX(), 0.001, "X 좌표가 올바르게 설정되어 있지 않습니다.");
        assertEquals(100, center.getY(), 0.001, "Y 좌표가 올바르게 설정되어 있지 않습니다.");
        assertEquals(20, ball.getRadius(), 0.001, "반지름 틀림");
        assertEquals(Color.RED, ball.getColor(), "색상이 올바르게 설정되어 있지 않습니다.");

    }

    @Test
    void testInitialBounds(){
        BoundedBall unboundedBall = new BoundedBall(new Point(50,50), 10, Color.BLUE);

        unboundedBall.setVelocity(new Vector2D(100, 100));
        unboundedBall.move(1.0);

        Point newCenter = unboundedBall.getCenter();

        assertEquals(150, newCenter.getX(), 0.001, "경계가 없을 때  X 이동이 제한되면 안됩니다.");
        assertEquals(150, newCenter.getY(), 0.001, "경계가 없을 때  Y 이동이 제한되면 안됩니다.");    
    }

     // 반발 계수는 다음 장에서 구현
    /*
    @Test
    public void testRestitutionSetterGetter() {
        ball.setRestitution(0.9);
        assertEquals(0.9, ball.getRestitution(), 0.001, "반발 계수 설정이 올바르지 않습니다");

        // 유효하지 않은 반발 계수
        assertThrows(IllegalArgumentException.class, () -> {
            ball.setRestitution(-0.1); // 음수
        }, "음수 반발 계수에 대해 예외가 발생하지 않았습니다");

        assertThrows(IllegalArgumentException.class, () -> {
            ball.setRestitution(1.1); // 1보다 큰 값
        }, "1보다 큰 반발 계수에 대해 예외가 발생하지 않았습니다");
    }
    */

    @Test
    void testWallCollisionLeft(){
        ball.moveTo(new Point(10, ball.getCenter().getY()));
        ball.setVelocity(new Vector2D(-50, 0));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getX() > 0 , "왼쪽 벽 충돌 후 X 속도가 양수가 되면 안됩니다.");
    }


        @Test
        void testWallCollisioRight(){
        ball.moveTo(new Point(780, ball.getCenter().getY()));
        ball.setVelocity(new Vector2D(50, 0));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getX() < 0 , "왼쪽 벽 충돌 후 X 속도가 음수가 되면 안됩니다.");
    }



        @Test
      void testWallCollisionTop(){
        ball.moveTo(new Point( ball.getCenter().getX(), 10));
        ball.setVelocity(new Vector2D(0, -50));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getY() > 0 , "왼쪽 벽 충돌 후 Y 속도가 양수가 되면 안됩니다.");
    }


        @Test
      void testWallCollisionBottom(){
        ball.moveTo(new Point( ball.getCenter().getY(), 580));
        ball.setVelocity(new Vector2D(0, 50));

        ball.move(0.1);

        assertTrue(ball.getVelocity().getY() < 0 , "왼쪽 벽 충돌 후 Y 속도가 음수가 되면 안됩니다.");
    }


    @Test
    void testInheritance(){

        assertTrue(ball instanceof MovableBall);
        assertTrue(ball instanceof PaintableBall);
        assertTrue(ball instanceof Ball);

        ball.setVelocity(new Vector2D(100, 75));
        Vector2D velocity = ball.getVelocity();
        assertEquals(100, velocity.getX(), 0.001);
        assertEquals(75, velocity.getY(), 0.001);

        Point oldCenter = ball.getCenter();

        ball.move(0.1);

        Point newCenter = ball.getCenter();

        assertEquals(oldCenter.getX() + 10, newCenter.getX(), 0.001);
        assertEquals(oldCenter.getY() + 7.5, newCenter.getY(), 0.001);

    }
    


                
}
