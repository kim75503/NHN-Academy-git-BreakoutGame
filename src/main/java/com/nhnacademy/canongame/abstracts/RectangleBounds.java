package com.nhnacademy.canongame.abstracts;

public class RectangleBounds extends Bounds{

    private double minX;
    private double minY;
    private double width;
    private double height;


    public RectangleBounds(double minX, double minY, double width, double height){
        if(width <= 0 || height <= 0){
            throw new IllegalArgumentException();
        }
        this.minX = minX;
        this.minY = minY;
        this.width = width;
        this.height = height;
    }

    @Override
    public double getMinX() {return minX;}
    @Override
    public double getMinY() {return minY;}
    @Override
    public double getMaxX() {return minX + width;}
    @Override
    public double getMaxY() {return minY + height;}



    

}
