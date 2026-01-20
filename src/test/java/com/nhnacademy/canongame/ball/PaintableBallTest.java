package com.nhnacademy.canongame.ball;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.configuration.Point;

import javafx.scene.paint.Color;

public class PaintableBallTest {

    @Test
    @DisplayName("상속 확인")
    void testExtends(){
        PaintableBall pb = new PaintableBall(10,10,10);
        
        assertTrue(pb instanceof PaintableBall);
    }

    @Test
    @DisplayName("생성자 정상 동작 / 기본 색상")
    void testConstructor(){
       PaintableBall pb = new PaintableBall(10,10,10);


        assertDoesNotThrow(()->{
            new PaintableBall(new Point(10,10), 10);
        });

        assertEquals(Color.RED, pb.getColor());
    }

    @Test
    @DisplayName("color null 생성")
    void testNullColor(){

          Color color = null;

        assertThrows(IllegalArgumentException.class, ()->{
            new PaintableBall(10,10, 10, color);
        });
    }


    @Test
    @DisplayName("setColor 동작")
    void testSetColor(){

        PaintableBall pb = new PaintableBall(10,10,10);

        pb.setColor(Color.BLUE);


        assertEquals(Color.BLUE, pb.getColor());
    }

    @Test
    @DisplayName("color null 생성")
    void testSetNullColor(){

          Color color = null;

        assertThrows(IllegalArgumentException.class, ()->{
            new PaintableBall(10,10, 10, color);
        });
    }

    @Test
    @DisplayName("부모 메서드 사용")
    void testExtendsMethod(){
        Point center = new Point(10, 10);
        PaintableBall pb = new PaintableBall(center,10);

        assertEquals(pb.getCenter(), center);
        assertEquals(pb.getRadius(), 10);
        assertEquals(pb.getArea(), Math.PI*10*10);

    
    }

    @Test
    @DisplayName("draw 호출 /null gc 처리")
    void testDraw(){

        PaintableBall pb = new PaintableBall(10,10,10);
        
        assertThrows(IllegalArgumentException.class, () -> pb.draw(null));
    }

}
