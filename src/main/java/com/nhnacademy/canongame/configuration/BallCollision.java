package com.nhnacademy.canongame.configuration;

import com.nhnacademy.canongame.balls.BoundedBall;

public class BallCollision {

    public static boolean areColliding(BoundedBall bb1,BoundedBall bb2){

        Point bb1center = bb1.getCenter();
        Point bb2center = bb2.getCenter();

        return bb1center.distanceTo(bb2center) < bb1.getRadius() + bb2.getRadius();
            
    }

     public static void resolveElasticCollision(BoundedBall bb1,BoundedBall bb2){
         if (!areColliding(bb1, bb2)) {
        return;
    }
        Point bb1center = bb1.getCenter();
        Point bb2center = bb2.getCenter();

        Vector2D v1 = bb1.getVelocity();
        Vector2D v2 = bb2.getVelocity();
        
        double nx = bb1center.getX() - bb2center.getX();
        double ny = bb1center.getY() - bb2center.getY();

        double dist2 = nx * nx + ny * ny;
        
        if( dist2 == 0){
            return ;
        }

        double dist = bb1center.distanceTo(bb2center);

        nx /= dist;
        ny /= dist;

        double rvx = v1.getX() - v2.getX();
        double rvy = v1.getY() - v2.getY();

        double relVelAlongNormal = rvx * nx + rvy * ny;

        if(relVelAlongNormal > 0){
            return ;
        }

        double j = -relVelAlongNormal;

        Vector2D newv1 = new Vector2D(v1.getX() + j *nx, v1.getY() + j * ny);
        Vector2D newv2 = new Vector2D(v2.getX() - j *nx, v2.getY() - j * ny);

        bb1.setVelocity(newv1);
        bb2.setVelocity(newv2);
    }

     public static void separateBalls(BoundedBall bb1,BoundedBall bb2){
        Point p1 = bb1.getCenter();
        Point p2 = bb2.getCenter();

        double dx = p1.getX() - p2.getX();
        double dy = p1.getY() - p2.getY();

        double dist2 = dx * dx + dy * dy;

        
        if (dist2 == 0) {
            double eps = 0.01;
            bb1.moveTo(new Point(p1.getX() + eps, p1.getY()));
            bb2.moveTo(new Point(p2.getX() - eps, p2.getY()));
            return;
        }

        double dist = Math.sqrt(dist2);
        double target = bb1.getRadius() + bb2.getRadius();
        double overlap = target - dist;

        if(overlap <= 0){
            return;
        }

        double nx = dx / dist;
        double ny = dy / dist;

        double push = overlap/ 2.0;

        bb1.moveTo(new Point(p1.getX() + nx * push, p1.getY() + ny * push));
        bb2.moveTo(new Point(p2.getX() - nx * push, p2.getY() - ny * push));
        
    }
}   
