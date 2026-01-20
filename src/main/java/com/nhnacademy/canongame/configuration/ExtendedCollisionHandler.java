package com.nhnacademy.canongame.configuration;

import java.util.List;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.BoundedBall;
import com.nhnacademy.canongame.balls.MovableBall;
import com.nhnacademy.canongame.box.Box;
import static com.nhnacademy.canongame.configuration.BallCollision.resolveElasticCollision;



public class ExtendedCollisionHandler {
    public enum CollisionSide {
    TOP, BOTTOM, LEFT, RIGHT, CORNER
    }
    public void checkBallToBallCollisions(List<Ball> balls){
        if (balls == null) {
            throw new IllegalArgumentException();
        }
        for(int i = 0; i < balls.size(); i++){
            Ball a = balls.get(i);
            if(a == null) continue;
            for(int j = i + 1 ; j < balls.size(); j++){
                Ball b = balls.get(j);
                if(b == null) continue;

                boolean collision = a.isColliding(b);

                if(collision) {
                    if(a instanceof BoundedBall mb1 && b instanceof BoundedBall mb2){
                        resolveElasticCollision(mb1, mb2);
                    }
                }
            }
        }

    }

    public void checkBallToBoxCollisions(List<Ball> balls, List<Box> boxes) {
    if (balls == null || boxes == null) {
        throw new IllegalArgumentException("balls or boxes is null");
    }

    for (Ball ball : balls) {
        if (!(ball instanceof MovableBall mb)) continue; // 움직이는 공만 처리

        double cx = mb.getCenter().getX();
        double cy = mb.getCenter().getY();
        double r  = mb.getRadius();

        for (Box box : boxes) {
            if (box == null) continue;

            double closestX = Math.max(box.getMinX(), Math.min(cx, box.getMaxX()));
            double closestY = Math.max(box.getMinY(), Math.min(cy, box.getMaxY()));

            double dx = cx - closestX;
            double dy = cy - closestY;

            if (dx * dx + dy * dy >= r * r) continue; // 충돌 아님

            CollisionSide side = detectCollisionSide(closestX, closestY, box);

            // 1) 속도 반전
            Vector2D v = mb.getVelocity();
            double vx = v.getX(), vy = v.getY();

            if (side == CollisionSide.LEFT || side == CollisionSide.RIGHT) vx = -vx;
            else if (side == CollisionSide.TOP || side == CollisionSide.BOTTOM) vy = -vy;
            else { vx = -vx; vy = -vy; }

            mb.setVelocity(new Vector2D(vx, vy));

            // 2) 겹침 해소(push out)
            Point c = mb.getCenter();
            if (side == CollisionSide.LEFT) {
                mb.moveTo(new Point(box.getMinX() - r, c.getY()));
            } else if (side == CollisionSide.RIGHT) {
                mb.moveTo(new Point(box.getMaxX() + r, c.getY()));
            } else if (side == CollisionSide.TOP) {
                mb.moveTo(new Point(c.getX(), box.getMinY() - r));
            } else if (side == CollisionSide.BOTTOM) {
                mb.moveTo(new Point(c.getX(), box.getMaxY() + r));
            }
        }
    }
}


    public CollisionSide detectCollisionSide(double x, double y, Box box) {
    if (box == null) {
        throw new IllegalArgumentException("box is null");
    }

    // 각 면까지의 거리
    double leftDist   = Math.abs(x - box.getMinX());
    double rightDist  = Math.abs(box.getMaxX() - x);
    double topDist    = Math.abs(y - box.getMinY());
    double bottomDist = Math.abs(box.getMaxY() - y);

    // 가장 가까운 거리
    double min = Math.min(
                    Math.min(leftDist, rightDist),
                    Math.min(topDist, bottomDist)
                 );

    // 코너 판정용 (최소 거리와 같은 면 개수)
    int count = 0;
    if (leftDist == min) count++;
    if (rightDist == min) count++;
    if (topDist == min) count++;
    if (bottomDist == min) count++;

    if (count >= 2) return CollisionSide.CORNER;
    if (leftDist == min) return CollisionSide.LEFT;
    if (rightDist == min) return CollisionSide.RIGHT;
    if (topDist == min) return CollisionSide.TOP;
    return CollisionSide.BOTTOM;   
}

}

