package com.nhnacademy.canongame.configuration;

public class Vector2D {
    private final double x;
    private final double y;

   public Vector2D(){
        this.x = 0;
        this.y = 0;
    }

    public Vector2D(double x, double y){
        this.x = x;
        this.y = y;
    }
    public static Vector2D zero() {
        return new Vector2D(0, 0);
    }

    public double getX(){ return this.x;}
    public double getY(){ return this.y;}

    public Vector2D add(Vector2D other){

        if(other == null){
            throw new IllegalArgumentException();
        }
        double addX = this.getX() + other.getX();
        double addY = this.getY() + other.getY();

        return new Vector2D(addX, addY);
    }

    public Vector2D subtract(Vector2D other){

        if(other == null){
            throw new IllegalArgumentException();
        }
        double subX = this.getX() - other.getX();
        double subY = this.getY() - other.getY();

        return new Vector2D(subX, subY);
    }

      public Vector2D multiply(double scalar){

        double mulX = this.getX() * scalar;
        double mulY = this.getY() * scalar;

        return new Vector2D(mulX, mulY);
    }

    public double magnitude(){
        return Math.sqrt(this.getX()*this.getX() + this.getY() * this.getY());
    }

    public Vector2D normalize(){
        if(this.getX() == 0 && this.getY() == 0){
            return new Vector2D(0,0);
        }
        return new Vector2D(this.getX()/this.magnitude(), this.getY()/this.magnitude());
    }

    public double dot(Vector2D other){
        if(other == null){
            throw new IllegalArgumentException();
        }
        
        double dotX = this.getX() * other.getX();
        double dotY = this.getY() * other.getY();

        return dotX + dotY;
    }



    

}
