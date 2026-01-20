package com.nhnacademy.canongame.worlds;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.canongame.box.Box;
import com.nhnacademy.canongame.interfaces.Collidable;
import com.nhnacademy.canongame.interfaces.Movable;
import com.nhnacademy.canongame.interfaces.Paintable;

import javafx.scene.canvas.GraphicsContext;

public class SimpleWorld {
    private List<Object> gameObjects;
    private List<Box> boundaries;

    private final double width;
    private final double height;

    public SimpleWorld(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException();
        }
        this.width = width;
        this.height = height;

        this.gameObjects = new ArrayList<>();
        this.boundaries = new ArrayList<>();

        createBoundaries();
    }
    public void addObject(Object obj){
          if (obj == null) {
            throw new IllegalArgumentException();
        }
        gameObjects.add(obj);
    }

    public void removeObject(Object obj){
        if (obj == null) {
            throw new IllegalArgumentException();
        }
        gameObjects.remove(obj);
    }

    public void createBoundaries(){
         boundaries.clear();

        double thickness = 10; // 벽 두께(임의)

        // ⚠️ 아래 Box 생성자는 "x, y, width, height" 형태라고 가정
        // 네 Box 생성자 형태가 다르면 여기만 맞춰 바꿔줘.
        Box top = new Box(0, -thickness, width, thickness);
        Box bottom = new Box(0, height, width, thickness);
        Box left = new Box(-thickness, 0, thickness, height);
        Box right = new Box(width, 0, thickness, height);

        boundaries.add(top);
        boundaries.add(bottom);
        boundaries.add(left);
        boundaries.add(right);
    }

    public void update(double deltaTime) {
    // 1. 모든 Movable 객체 이동
    for (Object obj : gameObjects) {
        if (obj instanceof Movable) {
            ((Movable) obj).move(deltaTime);
        }
    }

    // 2. 모든 Collidable 간 충돌 검사
    for (int i = 0; i < gameObjects.size(); i++) {
        for (int j = i + 1; j < gameObjects.size(); j++) {
            Object obj1 = gameObjects.get(i);
            Object obj2 = gameObjects.get(j);

            if (obj1 instanceof Collidable && obj2 instanceof Collidable) {
                Collidable c1 = (Collidable) obj1;
                Collidable c2 = (Collidable) obj2;

                if (c1.isColliding(c2)) {
                    c1.handleCollision(c2);
                    c2.handleCollision(c1);
                }
            }
        }
    }

    // 3. 경계와의 충돌 처리
    for (Object obj : gameObjects) {
        if (obj instanceof Collidable) {
            for (Box boundary : boundaries) {
                if (((Collidable) obj).isColliding(boundary)) {
                    ((Collidable) obj).handleCollision(boundary);
                }
            }
        }
    }
}

    public void render(GraphicsContext gc){
        if (gc == null) {
            throw new IllegalArgumentException();
        }

        // 경계 먼저 그리기 (Box가 Paintable이면)
        for (Box boundary : boundaries) {
            if (boundary instanceof Paintable) {
                ((Paintable) boundary).paint(gc);
            }
        }

        // 오브젝트 그리기
        for (Object obj : gameObjects) {
            if (obj instanceof Paintable) {
                ((Paintable) obj).paint(gc);
            }
        }
    }
    
}
