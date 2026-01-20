package com.nhnacademy.demo;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Random;

import com.nhnacademy.canongame.balls.MovableBall;
import com.nhnacademy.canongame.configuration.Point;
import com.nhnacademy.canongame.configuration.Vector2D;
import com.nhnacademy.canongame.worlds.MovableWorld;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class MovableWorldApp extends Application {

    private MovableWorld world;
    private Canvas canvas;
    private GraphicsContext gc;
    private Label fpsLabel;
    private Label ballcount;
    private Random random = new Random();

    // FPS 계산용 변수
    private long lastUpdate = 0;
    private int frameCount = 0;
    private long lastFpsTime = 0;
    boolean stopWorld = false;

    private final double WIDTH = 800;
    private final double HEIGHT = 600;
    @Override
    public void start(Stage stage) {
        // TODO: MovableWorld 생성 (800x600)
        world = new MovableWorld(WIDTH, HEIGHT);
        // TODO: Canvas 생성 및 GraphicsContext 획득
        canvas = new Canvas(WIDTH, HEIGHT);
         gc = canvas.getGraphicsContext2D();
        // TODO: FPS 라벨 생성
        fpsLabel = new Label("FPS: 0" );
        ballcount = new Label("ballcount: ");
        // TODO: 초기 공 10개 생성 (createMovingBalls 메서드)
        createMovingBalls(10);

        canvas.setOnMouseClicked(this::createMovingBalls);
        
        // TODO: AnimationTimer 생성 및 시작
        MovableBallDemo mb = new MovableBallDemo();
        mb.init(world, canvas,fpsLabel, ballcount);
        mb.start();
        
        // TODO: Scene, Stage 구성
        Pane root  = new Pane();
        root.getChildren().addAll(canvas, fpsLabel,ballcount);
        fpsLabel.relocate(10,10);
        ballcount.relocate(100, 10);
        
        Scene scene = new Scene(root, WIDTH, HEIGHT);
        scene.setOnKeyPressed(event -> pushedSpace(event, mb));
        stage.setScene(scene);
        stage.setTitle("MovableWorld Demo");
        stage.show();
    }   

    private void createMovingBalls(int count) {
        // TODO: count개의 랜덤 위치, 크기, 색상, 속도의 MovableBall 생성
           if(count < 0 ){
            throw new IllegalArgumentException();
        }
        for(int i = 0; i < count; i++){
        double radius = 5 + random.nextDouble() * 30;

        double x = radius + random.nextDouble() *(WIDTH - 2 *radius);
        double y = radius + random.nextDouble() *(HEIGHT - 2 *radius);

        
        double safeX = clamp(x, radius, WIDTH - radius);
        double safeY = clamp(y, radius, HEIGHT - radius);

        Vector2D velocity = new Vector2D(-100 + random.nextDouble() * 200,-100 + random.nextDouble() * 200);
        Point safeCenter = new Point(safeX, safeY);

        world.add(new MovableBall(safeCenter, radius, randomColor(),velocity));
        }
        // 랜덤 위치: 가장자리에서 반지름만큼 떨어진 곳
        // 랜덤 크기: 10~30 픽셀
        // 랜덤 색상: RGB 각각 0~1
        // 랜덤 속도: -100~100 pixels/second
    }

    private void createMovingBalls(MouseEvent event) {
        double radius = 5 + random.nextDouble() * 30;

        double x = event.getX();
        double y = event.getY();

        Vector2D velocity = new Vector2D(-100 + random.nextDouble() * 200,-100 + random.nextDouble() * 200);
        Point safeCenter = new Point(x, y);

        world.add(new MovableBall(safeCenter, radius, randomColor(),velocity));
    }
    private void pushedSpace(KeyEvent event , MovableBallDemo mb){ 
        if(event.getCode() == KeyCode.SPACE){
            stopWorld = !stopWorld;
            if(stopWorld){
                mb.stop();
            }else{
                mb.resetTime();
                mb.start();
            }
        }

    }
    

    
    private static double clamp(double v, double min, double max){
        return Math.max(min, Math.min(max, v));
    }

    private Color randomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());
    }


    public static void main(String[] args) {
        launch(args);
    }
}