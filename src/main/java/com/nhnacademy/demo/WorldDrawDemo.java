package com.nhnacademy.demo;

import java.util.Random;

import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.worlds.World;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;



public class WorldDrawDemo extends Application {

    private static final double WIDTH = 800;
    private static final double HEIGHT = 600;

    private World world;
    private Canvas canvas;
    private GraphicsContext gc;
    @Override
    public void start(Stage stage) {
        canvas = new Canvas(WIDTH, HEIGHT);
        gc = canvas.getGraphicsContext2D();

        // World 생성 및 공 추가
        world = new World(WIDTH, HEIGHT);
  
        createRandomBalls(5);

        // World 그리기
        world.draw(gc);

        canvas.setOnMouseClicked(this::handleMouseClick);

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);
        stage.setTitle("World Draw Test - " + world.getBallCount() + " balls");
        stage.setScene(scene);
        stage.show();
    }

    private void createRandomBalls(int count){
        if(count < 0 )
            throw new IllegalArgumentException();

        Random random = new Random();

        for(int i = 0 ; i < count; i++){
            
            double radius = 5 + random.nextDouble() * 15;

            double x = radius + random.nextDouble() * (WIDTH - 2 * radius);
            double y = radius + random.nextDouble() * (HEIGHT - 2 * radius);

            Color color = Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());

            world.add(new PaintableBall(x, y, radius, color));
        }
    }

    private void handleMouseClick(MouseEvent event){
        Random random = new Random();

        double x = event.getX();
        double y = event.getY();

        double radius = 10 + random.nextDouble() * 30;
        Color color = Color.color(random.nextDouble(),random.nextDouble(),random.nextDouble());

        double safeX = clamp(x, radius, WIDTH - radius);
        double safeY = clamp(y, radius, HEIGHT - radius);

         world.add(new PaintableBall(safeX, safeY, radius, color));

        world.draw(gc);
    }

    private static double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }

    public static void main(String[] args) {
        launch(args);
    }
}