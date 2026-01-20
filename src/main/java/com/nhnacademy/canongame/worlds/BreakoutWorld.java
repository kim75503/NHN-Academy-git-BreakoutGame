package com.nhnacademy.canongame.worlds;

import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.canongame.breakoutgame.Ball;
import com.nhnacademy.canongame.breakoutgame.Paddle;
import com.nhnacademy.canongame.breakoutgame.PowerUp;
import com.nhnacademy.canongame.breakoutgame.bricks.ExplodingBrick;
import com.nhnacademy.canongame.breakoutgame.bricks.SimpleBrick;
import com.nhnacademy.canongame.breakoutgame.bricks.StaticObject;
import com.nhnacademy.canongame.breakoutgame.bricks.UnbreakableBrick;
import com.nhnacademy.canongame.breakoutgame.specialeffects.PowerUpProvider;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.interfaces.Collidable;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BreakoutWorld {
    private final List<Collidable> collidables = new ArrayList<>();

    private final List<UnbreakableBrick> walls = new ArrayList<>();
    private final List<StaticObject> bricks = new ArrayList<>();   // 또는 List<Collidable>
    private final List<Ball> balls = new ArrayList<>();
    private Paddle paddle;
    private final List<PowerUp> powerUps = new ArrayList<>();

    private int score = 0;
    private int lives = 3;


    public int getScore() { return score; }
    public int getBrickCount() { return bricks.size(); }
    public void clearBricks() { bricks.clear(); }


    public void setPaddle(Paddle paddle) {
    this.paddle = paddle;
}

public void addBall(Ball ball) {
    balls.add(ball);
}

public void addBrick(StaticObject brick) {
    bricks.add(brick);
}

public void addWall(UnbreakableBrick wall) {
    walls.add(wall);
}

public void addPowerUp(PowerUp powerUp) {
    powerUps.add(powerUp);
}



    public void update(double dt) {
    if (paddle != null) paddle.update();

    for (Ball ball : balls) {
        ball.move(dt);
    }

    for (PowerUp p : powerUps) {
        p.move(dt);
    }
     handleCollisions();   // 다음 단계
     cleanup();     
}

private void handleCollisions() {
    for (Ball ball : balls) {
        for (UnbreakableBrick wall : walls) {
            if (ball.isColliding(wall)) {
                ball.handleCollision(wall);
                wall.handleCollision(ball);
            }
        }
    }

for (Ball ball : balls) {
    if (paddle != null && ball.isColliding(paddle)) {

        Vector2D v = ball.getVelocity();
        double speed = (v == null)
                ? 250
                : Math.sqrt(v.getX() * v.getX() + v.getY() * v.getY());

        paddle.applyBounceToBall(ball, speed);

        ball.moveTo(new Point(
                ball.getCenter().getX(),
                paddle.getBounds().getMinY() - ball.getRadius() - 1
        ));
    }
}

    List<StaticObject> destroyedBricks = new ArrayList<>();

    for (Ball ball : balls) {
        for (StaticObject brick : bricks) {
            if (ball.isColliding(brick)) {
                ball.handleCollision(brick);
                brick.handleCollision(ball);

                // 파괴된 벽돌 처리
                if (brick instanceof com.nhnacademy.canongame.breakoutgame.specialeffects.Breakable b
                        && b.isDestroyed()) {

                    handleBrickDestruction(brick);
                    destroyedBricks.add(brick);
                }
            }
        }
    }

    bricks.removeAll(destroyedBricks);
    for (PowerUp p : powerUps) {
    if (!p.isCollected() && paddle != null && p.isColliding(paddle)) {
        p.handleCollision(paddle);   
        if (p.isCollected()) {
            applyPowerUp(p);         
        }
    }
}

}

private void handleBrickDestruction(StaticObject brick) {

    // 점수
    if (brick instanceof SimpleBrick sb) {
        score += sb.getPoints();
    }

    // 폭발 벽돌
    if (brick instanceof ExplodingBrick eb && eb.shouldExplodeNow()) {
        eb.explode(new ArrayList<>(bricks));
    }

    // 파워업 드롭
    if (brick instanceof PowerUpProvider p) {
        p.dropPowerUp().ifPresent(powerUps::add);
    }
}

private void cleanup() {
    powerUps.removeIf(PowerUp::isCollected);
    balls.removeIf(Ball::isDestroyed);
    bricks.removeIf(b -> (b instanceof com.nhnacademy.canongame.breakoutgame.specialeffects.Breakable br)
                         && br.isDestroyed());
}


 public int getBreakableBrickCount() {
    int count = 0;
    for (StaticObject b : bricks) {
        if (b instanceof com.nhnacademy.canongame.breakoutgame.specialeffects.Breakable) {
            count++;
        }
    }
    return count;
}


private void applyPowerUp(PowerUp p) {
    switch (p.getType()) {
        case WIDER_PADDLE -> {
            paddle.setWidth(paddle.getWidth() * 1.3);
        }

        case MULTI_BALL -> {
            if (balls.isEmpty()) return;
            Ball base = balls.get(0);

            Vector2D v = base.getVelocity();
            if (v == null) v = new Vector2D(180, -220);

            Point spawn = new Point(
                paddle.getBounds().getMinX() + paddle.getWidth() / 2.0,
                paddle.getBounds().getMinY() - 30
            );

            Ball b1 = new Ball(spawn, 10, Color.BLUE);
            b1.setVelocity(new Vector2D(Math.abs(v.getX()), -Math.abs(v.getY())));
            balls.add(b1);

            Ball b2 = new Ball(spawn, 10, Color.BLUE);
            b2.setVelocity(new Vector2D(-Math.abs(v.getX()), -Math.abs(v.getY())));
            balls.add(b2);
        }

        case EXTRA_LIFE -> {
            lives++;
        }

        case SLOW_BALL -> {
            for (Ball ball : balls) {
                Vector2D v = ball.getVelocity();
                if (v != null) {
                    ball.setVelocity(new Vector2D(v.getX() * 0.75, v.getY() * 0.75));
                }
            }
        }
        case LASER, STICKY_PADDLE -> { }
    }
}


public void render(GraphicsContext gc) {
    for (UnbreakableBrick wall : walls) {
        wall.paint(gc);
    }

    for (StaticObject brick : bricks) {
        brick.paint(gc);
    }

    if (paddle != null) {
        paddle.paint(gc);
    }

    for (Ball ball : balls) {
        ball.paint(gc);
    }

    for (PowerUp p : powerUps) {
        p.paint(gc);
    }
}
public int getBallCount() { return balls.size(); }
public int getLives() { return lives; }

public Paddle getPaddle() {
    return paddle;
}

public void removeBallsOutOfBounds(double height) {
    balls.removeIf(b -> b.getCenter().getY() > height + 50);
}

public void resetBallAndPaddle(double worldWidth, double worldHeight) {
    if (paddle == null) return;

    paddle.resetSize();
    double px = (worldWidth - paddle.getWidth()) / 2.0;
    double py = worldHeight - 60;
    paddle.setPosition(new Point(px, py));  

    balls.clear();
    Ball ball = new Ball(new Point(worldWidth / 2.0, py - 30), 10, Color.BLUE);
    ball.setVelocity(new Vector2D(180, -220));
    balls.add(ball);
}




}

