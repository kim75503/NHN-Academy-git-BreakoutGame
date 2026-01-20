package com.nhnacademy.canongame.configuration;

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

    public Point add(Vector2D vector){
        if(vector == null){
            throw new IllegalArgumentException();
        }
        double addX = this.getX() + vector.getX();
        double addY = this.getY() + vector.getY();
        return new Point(addX, addY);
    }

    public Vector2D subtract(Point other){

        if(other == null){
            throw new IllegalArgumentException();
        }
        double subX = this.getX() - other.getX();
        double subY = this.getY() - other.getY();

        return new Vector2D(subX, subY);
    }

}
