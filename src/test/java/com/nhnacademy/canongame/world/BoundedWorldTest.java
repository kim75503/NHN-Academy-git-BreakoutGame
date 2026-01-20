package com.nhnacademy.canongame.world;

import javafx.scene.canvas.GraphicsContext;


import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.nhnacademy.canongame.balls.BoundedBall;
import com.nhnacademy.canongame.configuration.CollisionDetector;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.worlds.BoundedWorld;
import com.nhnacademy.canongame.worlds.MovableWorld;
import com.nhnacademy.canongame.worlds.World;

import static org.junit.jupiter.api.Assertions.*;


public class BoundedWorldTest {

    private BoundedWorld world;

    @BeforeEach
    public void setUp() {
        world = new BoundedWorld(800, 600);
    }

    @Test
    void testBoundedWorldCreation(){
        assertEquals(800, world.getWidth());
        assertEquals(600, world.getHeight());
    }

    @Test
    void testWallCollisionHandling(){
        BoundedBall ball = new BoundedBall(new Point(10,300), 20, Color.RED);
        ball.setVelocity(new Vector2D(-50, 0));
        world.add(ball);

        world.update(0.1);

        assertTrue(ball.getVelocity().getX() > 0 );
        assertTrue(ball.getVelocity().getX() >= ball.getRadius() );


    }

    @Test
    void testBallBallCollisionHandling(){
        BoundedBall b1 = new BoundedBall(new Point(100,300),20, Color.RED);
        BoundedBall b2 = new BoundedBall(new Point(200,300),20, Color.BLUE);

        b1.setVelocity(new Vector2D(100,0));
        b2.setVelocity(new Vector2D(-50,0));

        world.add(b1);
        world.add(b2);

        double initialMomentum = b1.getVelocity().getX() + b2.getVelocity().getX();

        world.update(0.5);

        double finalMomentum = b1.getVelocity().getX() + b2.getVelocity().getX();

        assertEquals(initialMomentum, finalMomentum, 1.0);

        assertFalse(CollisionDetector.areColliding(b1,b2));

    }
    
    @Test
    void testMultipleBallCollisions(){

        BoundedBall b1 = new BoundedBall(new Point(100, 300), 15, Color.RED);
        BoundedBall b2 = new BoundedBall(new Point(200, 300), 15, Color.BLUE);
        BoundedBall b3 = new BoundedBall(new Point(300, 300), 15, Color.GRAY);

        b1.setVelocity(new Vector2D(150, 0));
        b2.setVelocity(new Vector2D(0, 0));
        b3.setVelocity(new Vector2D(-100, 0));

        world.add(b1);
        world.add(b2);
        world.add(b3);

        for(int i = 0 ; i < 10; i ++){
            world.update(0.01);
        }

        assertFalse(CollisionDetector.areColliding(b1, b2));
        assertFalse(CollisionDetector.areColliding(b2, b3));
        assertFalse(CollisionDetector.areColliding(b1, b3));
    }


    @Test
    void testCornerBounce(){
        BoundedBall ball = new BoundedBall(new Point(25, 25), 20, Color.YELLOW );
        ball.setVelocity(new Vector2D(-50,-50));

        world.add(ball);

        world.update(0.1);

        assertTrue(ball.getVelocity().getX() >0);
        assertTrue(ball.getVelocity().getY() >0);
        
    }

        @Test
    void testInheritance(){
        assertTrue(world instanceof MovableWorld);
        assertTrue(world instanceof World);

        BoundedBall ball = new BoundedBall(new Point(100,100), 20, Color.CYAN);
        world.add(ball);
        assertEquals(1, world.getBallCount());
    }

    @Test
    void testRender(){
        GraphicsContext gc = Mockito.mock(GraphicsContext.class);
        BoundedBall ball = new BoundedBall(new Point(100,100),20, Color.MAGENTA);
        world.add(ball);

        assertDoesNotThrow(() -> {
            world.draw(gc);
        });
    }
    

}
