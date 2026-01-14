package com.nhnacademy.demo;

import java.util.Random;

import com.nhnacademy.canongame.BoundedBall;
import com.nhnacademy.canongame.BoundedWorld;
import com.nhnacademy.canongame.MovableBall;
import com.nhnacademy.canongame.Point;
import com.nhnacademy.canongame.Vector2D;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class BoundedWorldApp extends Application {
    private BoundedWorld world;
    private Canvas canvas;
    Random random = new Random();
    @Override
    public void start(Stage primaryStage) {
        world = new BoundedWorld(800, 600);
        canvas = new Canvas(800, 600);

        // 여러 공 추가
        
        for (int i = 0; i < 5; i++) {
            BoundedBall ball = new BoundedBall(
                new Point(100 + i * 120, 300),
                15 + random.nextInt(15),
                Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble())
            );
            ball.setVelocity(new Vector2D(
                -100 + random.nextInt(200),
                -100 + random.nextInt(200)
            ));
            world.add(ball);
        }

        AnimationTimer timer = new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }
                double deltaTime = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                world.update(deltaTime);

                GraphicsContext gc = canvas.getGraphicsContext2D();
                gc.setFill(Color.WHITE);
                gc.fillRect(0, 0, 800, 600);
                world.draw(gc);
            }
        };
        timer.start();
        
        canvas.setOnMouseClicked(this::createMovingBalls);

        Scene scene = new Scene(new Pane(canvas), 800, 600);
        primaryStage.setTitle("Bounded World Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void createMovingBalls(MouseEvent event) {
        double radius = 5 + random.nextDouble() * 30;

        double x = event.getX();
        double y = event.getY();

        Vector2D velocity = new Vector2D(-100 + random.nextDouble() * 200,-100 + random.nextDouble() * 200);
        Point safeCenter = new Point(x, y);

        world.add(new BoundedBall(safeCenter, radius, randomColor(),velocity));
    }

    private Color randomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());
    }

    public static void main(String[] args) {
        launch(args);
    }
}