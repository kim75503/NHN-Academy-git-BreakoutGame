package com.nhnacademy.canongame;

public class Point {
    private final double x;
    private final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distanceTo(Point other) {
        // TODO: 피타고라스 정리를 사용하여 거리 계산
        // sqrt((x2-x1)² + (y2-y1)²)
        if(other == null){
            throw new NullPointerException();
        }
        double xPoint = this.getX() - other.getX();
        double yPoint = this.getY() - other.getY();


        return Math.sqrt(xPoint*xPoint + yPoint*yPoint);
    }
}
