package com.nhnacademy.canongame.configuration;

import com.nhnacademy.canongame.balls.BoundedBall;

public final class CollisionDetector {
    public enum Wall {
    LEFT, RIGHT, TOP, BOTTOM;
}

public static boolean areColliding(BoundedBall b1, BoundedBall b2) {
    return BallCollision.areColliding(b1, b2);
}

    public static class WallCollision{
        private final Wall wall;
        private final double penetration;

        public WallCollision(Wall wall, double penetration){
            this.wall = wall;
            this.penetration = penetration;
        }

        public Wall getWall(){return this.wall;}
        public double getPenetration(){return this.penetration;}

    }

    public static WallCollision checkWallCollision(BoundedBall b,double minX,double minY,double maxX,double maxY){
        Point c = b.getCenter();
        double r = b.getRadius();
        double leftLimit = minX + r;
        double rightLimit = maxX - r;
        double topLimit = minY + r;
        double bottomLimit = maxY - r;

        double x = c.getX();
        double y = c.getY();

        if(x < leftLimit) return new WallCollision(Wall.LEFT, leftLimit - x );
        if(x > rightLimit) return new WallCollision(Wall.RIGHT, x - rightLimit );
        if(y < topLimit) return new WallCollision(Wall.TOP, topLimit - y );
        if(y > bottomLimit) return new WallCollision(Wall.BOTTOM, y - bottomLimit );

        return null;
    }

    public static void resolveWallCollision(BoundedBall ball, WallCollision collision) {
    if (collision == null) return;

    Vector2D v = ball.getVelocity();
    Point c = ball.getCenter();
    double p = collision.getPenetration(); // 얼마나 뚫고 나갔는지

    switch (collision.getWall()) {
        case LEFT:
            // 위치를 오른쪽으로 p만큼 밀기
            ball.moveTo(new Point(c.getX() + p, c.getY()));
            // x속도 반전
            ball.setVelocity(new Vector2D(-v.getX(), v.getY()));
            break;

        case RIGHT:
            ball.moveTo(new Point(c.getX() - p, c.getY()));
            ball.setVelocity(new Vector2D(-v.getX(), v.getY()));
            break;

        case TOP:
            ball.moveTo(new Point(c.getX(), c.getY() + p));
            ball.setVelocity(new Vector2D(v.getX(), -v.getY()));
            break;

        case BOTTOM:
            ball.moveTo(new Point(c.getX(), c.getY() - p));
            ball.setVelocity(new Vector2D(v.getX(), -v.getY()));
            break;
        }
    }
}
