package com.nhnacademy.canongame.breakoutgame;

import com.nhnacademy.canongame.breakoutgame.bricks.ExplodingBrick;
import com.nhnacademy.canongame.breakoutgame.bricks.PowerUpBrick;
import com.nhnacademy.canongame.breakoutgame.bricks.SimpleBrick;
import com.nhnacademy.canongame.breakoutgame.bricks.UnbreakableBrick;
import com.nhnacademy.canongame.breakoutgame.specialeffects.PowerUpFactory;
import com.nhnacademy.canongame.breakoutgame.specialeffects.PowerUpType;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.worlds.BreakoutWorld;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class BreakoutGame extends Application {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private BreakoutWorld world;
    private long lastTime = 0;
    private int lives = 3;
    private int level = 1;




    @Override
public void start(Stage stage) {
    Canvas canvas = new Canvas(WIDTH, HEIGHT);
    GraphicsContext gc = canvas.getGraphicsContext2D();

    world = new BreakoutWorld();


    initializeWorld();       
    initializeLevel(level);   

    AnimationTimer gameLoop = new AnimationTimer() {
        @Override
        public void handle(long now) {
            if (lastTime == 0) {
                lastTime = now;
                return;
            }

            int before = world.getBallCount();

            double deltaTime = (now - lastTime) / 1_000_000_000.0;
            lastTime = now;

            // 업데이트
            world.update(deltaTime);

            world.removeBallsOutOfBounds(HEIGHT);
            int after = world.getBallCount();

            // 라이프 감소 + 리셋
            if (before > 0 && after == 0) {
                lives--;
                if (lives > 0) {
                    world.resetBallAndPaddle(WIDTH, HEIGHT);
                } else {
                    this.stop();
                    return;
                }
            }

            // 렌더
            gc.clearRect(0, 0, WIDTH, HEIGHT);
            world.render(gc);

            gc.setFill(Color.BLACK);
            gc.fillText("Lives: " + lives, 10, 20);
            gc.fillText("Level: " + level, 10, 40);
            gc.fillText("Score: " + world.getScore(), 10, 60);

            if (world.getBreakableBrickCount() == 0) {
                    if (level >= 3) {
                this.stop(); // 클리어
                return;
                }
                level++;
                world.clearBricks();
                initializeLevel(level);
                world.resetBallAndPaddle(WIDTH, HEIGHT);
            }
        }
    };

    canvas.setOnMouseMoved(e -> {
        Paddle p = world.getPaddle();
        if (p != null) p.setTargetX(e.getX());
    });

    gameLoop.start();

    StackPane root = new StackPane(canvas);
    stage.setScene(new Scene(root));
    stage.setTitle("Breakout Game");
    stage.show();
}


private void initializeLevel(int level) {

    // 파워업은 레벨 1~3에서만 나오게
    final boolean powerUpEnabled = (level >= 1 && level <= 3);
    final double powerUpChance = 0.35;

    PowerUpFactory randomFactory = (center) -> {
        PowerUpType[] types = {
                PowerUpType.WIDER_PADDLE,
                PowerUpType.MULTI_BALL,
                PowerUpType.SLOW_BALL
        };
        int idx = (int) (Math.random() * types.length);
        return new PowerUp(center, types[idx]);
    };

    double brickW = 60;
    double brickH = 25;
    double startX = 50;
    double startY = 60;
    double gap = 8;

    int rows = Math.min(3 + level, 8);
    int cols = 10;

    for (int row = 0; row < rows; row++) {
        for (int col = 0; col < cols; col++) {

            double x = startX + col * (brickW + gap);
            double y = startY + row * (brickH + gap);

            if (level >= 3 && row % 3 == 0 && col % 2 == 0) {
                world.addBrick(new UnbreakableBrick(
                        new Point(x, y), brickW, brickH, Color.DARKGRAY
                ));
                continue;
            }

            if (level >= 2 && row % 2 == 1 && col % 4 == 0) {
                world.addBrick(new ExplodingBrick(
                        new Point(x, y), brickW, brickH, Color.RED, 1, 150, 120.0
                ));
                continue;
            }

            if (powerUpEnabled && Math.random() < powerUpChance) {
                world.addBrick(new PowerUpBrick(
                        new Point(x, y),
                        brickW, brickH,
                        Color.GOLD,
                        1,
                        120,
                        randomFactory
                ));
            } else {
                world.addBrick(new SimpleBrick(
                        new Point(x, y), brickW, brickH, Color.ORANGE, 1, 100
                ));
            }
        }
    }
}




private void initializeWorld() {
    // 1) Paddle
    Paddle paddle = new Paddle(
            350, 540, 120, 20,
            600,
            Color.DODGERBLUE
    );
    world.setPaddle(paddle);

    // 2) Ball (velocity 꼭 설정!)
    Ball ball = new Ball(new Point(400, 500), 10, Color.BLUE);
    ball.setVelocity(new Vector2D(180, -220));
    world.addBall(ball);

    // 3) Walls (top/left/right)
    double t = 20;
    world.addWall(new UnbreakableBrick(new Point(0, 0), WIDTH, t, Color.GRAY));              // top
    world.addWall(new UnbreakableBrick(new Point(0, 0), t, HEIGHT, Color.GRAY));             // left
    world.addWall(new UnbreakableBrick(new Point(WIDTH - t, 0), t, HEIGHT, Color.GRAY));     // right
}



    public static void main(String[] args) {
        launch(args);
    }
}
