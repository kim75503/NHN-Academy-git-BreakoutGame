package com.nhnacademy.canongame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PointTest {
    // 테스트에서 공통으로 사용할 객체 선언
    private Point p1;
    private Point p2;

    // @BeforeEach: 각 테스트 메서드 실행 전에 호출됨
    // 테스트 간 독립성 보장 (매번 새로운 객체 생성)
    @BeforeEach
    void setUp() {
     //   p1 = new Point(0, 0);
     //   p2 = new Point(3, 4);
    }

    // @Test: 이 메서드가 테스트임을 JUnit에 알림
    // @DisplayName: 테스트 결과에 표시될 이름 (한글 가능)
    @Test
    @DisplayName("생성자가 올바르게 작동하는지 테스트")
    void testConstructor() {
    }

    @Test
    @DisplayName("거리 계산이 정확한지 테스트")
    void testDistanceTo() {
    }

    @Test
    @DisplayName("null 입력시 예외 발생 테스트")
    void testDistanceToNull() {
    }
}