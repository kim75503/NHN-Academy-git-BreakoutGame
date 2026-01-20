package com.nhnacademy.canongame.configuration;


import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName; // 정적 임포트: assertEquals 등을 직접 사용
import org.junit.jupiter.api.Test;

import com.nhnacademy.canongame.configuration.Point;

public class PointTest {

    // 테스트에서 공통으로 사용할 객체 선언
    private Point p1;
    private Point p2;

    // @BeforeEach: 각 테스트 메서드 실행 전에 호출됨
    // 테스트 간 독립성 보장 (매번 새로운 객체 생성)
    @BeforeEach
    void setUp() {
        p1 = new Point(0, 0);
        p2 = new Point(3, 4);
    }

    // @Test: 이 메서드가 테스트임을 JUnit에 알림
    // @DisplayName: 테스트 결과에 표시될 이름 (한글 가능)
    @Test
    @DisplayName("생성자가 올바르게 작동하는지 테스트")
    void testConstructor() {
        Point p = new Point(1, 2);

        assertAll(
            ()-> assertEquals(1, p.getX()),
            ()-> assertEquals(2, p.getY())
        );
    }

    @Test
    @DisplayName("거리 계산이 정확한지 테스트")
    void testDistanceTo() {
        Point p1 = new Point(3, 3);
        Point p2 = new Point(1, 5);

        double distance = p1.distanceTo(p2);
        double test = Math.sqrt(8);

        assertEquals(test, distance);
    }

    @Test
    @DisplayName("null 입력시 예외 발생 테스트")
    void testDistanceToNull() {
        Point p1 = new Point(3, 3);
        
        assertThrows(NullPointerException.class, ()->{
            p1.distanceTo(null);
        });
    }
}