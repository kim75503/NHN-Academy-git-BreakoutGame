package com.nhnacademy.canongame.configuration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;

public class PointVectorTest {

    @Test
    @DisplayName("Point + Vector2D")
    void testAddPointVector(){
        Point p1 = new Point(10, 10);
        Vector2D v1 = new Vector2D(10, 10);

        Point result = p1.add(v1);

        assertEquals(20.0, result.getX(), 0.001, "add 결과 X가 잘못되었습니다");
        assertEquals(20.0, result.getY(), 0.001, "add 결과 Y가 잘못되었습니다");

        // 원본 불변 확인(선택)
        assertEquals(10.0, p1.getX(), 0.001);
        assertEquals(10.0, p1.getY(), 0.001);

    }

    @Test
    @DisplayName("Point - Point")
    void testsudPointVector(){

        Point p1 = new Point(20, 20);
        Point p2 = new Point(10, 10);

        Vector2D result = p1.subtract(p2);

        assertEquals(10.0, result.getX(), 0.001, "subtract 결과 X가 잘못되었습니다");
        assertEquals(10.0, result.getY(), 0.001, "subtract 결과 Y가 잘못되었습니다");
        
    }
}
