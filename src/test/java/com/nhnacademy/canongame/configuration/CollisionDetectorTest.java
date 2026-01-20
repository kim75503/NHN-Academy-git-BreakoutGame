package com.nhnacademy.canongame.configuration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.BoundedBall;
import com.nhnacademy.canongame.configuration.CollisionDetector;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

import javafx.scene.paint.Color;

public class CollisionDetectorTest {

    @Test
    void testWallCollisionDetection(){
        BoundedBall ball = new BoundedBall(new Point(15, 100 ),20, Color.RED);

        CollisionDetector.WallCollision collision = CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);
        assertNotNull(collision, "벽 출동이 감지되지 않았습니다.");
        assertEquals(CollisionDetector.Wall.LEFT, collision.getWall());
        assertEquals(5, collision.getPenetration(), 0.001);

        ball.moveTo(new Point(785,100));
        collision = CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);
        assertEquals(CollisionDetector.Wall.RIGHT, collision.getWall());
        assertEquals(5, collision.getPenetration(), 0.001);
        
        ball.moveTo(new Point(100,15));
        collision = CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);
        assertEquals(CollisionDetector.Wall.TOP, collision.getWall());
        
        ball.moveTo(new Point(100,585));
        collision = CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);
        assertEquals(CollisionDetector.Wall.BOTTOM, collision.getWall());

        ball.moveTo(new Point(400,300));
        collision = CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);
        assertNull(collision);
        
        
    }

    @Test
    void testWallCollisionResponse(){
        BoundedBall ball = new BoundedBall(new Point(10, 300), 20, Color.RED);
        ball.setVelocity(new Vector2D(-50, 0));

        CollisionDetector.WallCollision collision = CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);
        assertEquals(CollisionDetector.Wall.LEFT, collision.getWall());

        CollisionDetector.resolveWallCollision(ball, collision);

        assertTrue(ball.getVelocity().getX() > 0 );
    }
    @Test
public void testWallCollisionUsage() {
    BoundedBall ball = new BoundedBall(new Point(10, 100), 20);

    // CollisionDetector를 통해 WallCollision 객체를 얻음
    CollisionDetector.WallCollision collision =
        CollisionDetector.checkWallCollision(ball, 0, 0, 800, 600);

    // 충돌 정보 확인
    if (collision != null) {
        CollisionDetector.Wall wall = collision.getWall();
        double penetration = collision.getPenetration();

        System.out.println("충돌한 벽: " + wall);
        System.out.println("침투 깊이: " + penetration);
    }
}
}
