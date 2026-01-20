package com.nhnacademy.canongame.world;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.worlds.World;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

public class WorldDrawTest {

    @BeforeAll
    static void initJavaFx() throws Exception {
        // JavaFX 런타임 1회 초기화
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(latch::countDown);
        assertTrue(latch.await(3, TimeUnit.SECONDS));
    }

    private GraphicsContext createGc(double w, double h) {
        Canvas canvas = new Canvas(w, h);
        return canvas.getGraphicsContext2D();
    }

    @Test
    @DisplayName("draw 호출: 예외 없이 실행")
    void testDrawDoesNotThrow() {
        World world = new World(100, 100);
        GraphicsContext gc = createGc(100, 100);

        assertDoesNotThrow(() -> world.draw(gc));
    }

    @Test
    @DisplayName("빈 World draw: 공이 없어도 정상 동작")
    void testDrawEmptyWorld() {
        World world = new World(100, 100);
        GraphicsContext gc = createGc(100, 100);

        assertDoesNotThrow(() -> world.draw(gc));
        assertEquals(0, world.getBallCount());
    }

    @Test
    @DisplayName("여러 공 draw: 여러 공이 있어도 정상 동작")
    void testDrawMultipleBalls() {
        World world = new World(200, 200);
        GraphicsContext gc = createGc(200, 200);

        world.add(new PaintableBall(50, 50, 10));
        world.add(new PaintableBall(100, 100, 20));
        world.add(new Ball(150, 150, 10)); 
        
        assertDoesNotThrow(() -> world.draw(gc));
    }
}
