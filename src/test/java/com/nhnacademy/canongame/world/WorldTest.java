package com.nhnacademy.canongame.world;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.worlds.World;

public class WorldTest {
    @Test
    @DisplayName("생성자 정상 동작")
    void testConstructor() {
        World world = new World(100, 200);

        assertEquals(100, world.getWidth());
        assertEquals(200, world.getHeight());
    }

    @Test
    @DisplayName("크기 유효성 - 0 이하일 때 예외")
    void testInvalidSize() {
        assertThrows(IllegalArgumentException.class, () -> new World(0, 100));
        assertThrows(IllegalArgumentException.class, () -> new World(100, 0));
        assertThrows(IllegalArgumentException.class, () -> new World(-1, 100));
        assertThrows(IllegalArgumentException.class, () -> new World(100, -1));
    }

    @Test
    @DisplayName("add 정상 동작")
    void testAddBall() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        world.add(ball);

        assertEquals(1, world.getBallCount());
    }

    @Test
    @DisplayName("add null")
    void testAddNull() {
        World world = new World(100, 100);

        assertThrows(IllegalArgumentException.class, () -> world.add(null));
    }

    @Test
    @DisplayName("add 경계 초과")
    void testAddOutOfBounds() {
        World world = new World(100, 100);
        Ball ball = new Ball(95, 50, 10); // 오른쪽 경계 초과

        assertThrows(IllegalArgumentException.class, () -> world.add(ball));
    }

    @Test
    @DisplayName("경계 내부 공")
    void testAddInsideBounds() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        assertDoesNotThrow(() -> world.add(ball));
        assertEquals(1, world.getBallCount());
    }

    @Test
    @DisplayName("경계 접하는 공")
    void testAddOnBoundary() {
        World world = new World(100, 100);
        Ball ball = new Ball(10, 10, 10); // 왼쪽/위쪽 경계에 딱 맞음

        assertDoesNotThrow(() -> world.add(ball));
    }

    @Test
    @DisplayName("remove 정상 동작")
    void testRemoveBall() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        world.add(ball);
        world.remove(ball);

        assertEquals(0, world.getBallCount());
    }

    @Test
    @DisplayName("remove 없는 공")
    void testRemoveNotExist() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        assertThrows(NoSuchElementException.class, () -> world.remove(ball));
    }

    @Test
    @DisplayName("clear")
    void testClear() {
        World world = new World(100, 100);

        world.add(new Ball(30, 30, 10));
        world.add(new Ball(60, 60, 10));

        world.clear();

        assertEquals(0, world.getBallCount());
    }


    @Test
    @DisplayName("방어적 복사")
    void testDefensiveCopy() {
        World world = new World(100, 100);
        Ball ball = new Ball(50, 50, 10);

        world.add(ball);

        List<Ball> balls = world.getBalls();
        balls.clear(); // 외부 리스트 수정

        // 내부 상태는 영향 없어야 함
        assertEquals(1, world.getBallCount());
    }
}
