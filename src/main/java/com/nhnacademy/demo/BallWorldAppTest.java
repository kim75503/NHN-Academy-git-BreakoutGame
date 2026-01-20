package com.nhnacademy.demo;

import java.util.List;
import java.util.Random;

import com.nhnacademy.canongame.balls.Ball;
import com.nhnacademy.canongame.balls.PaintableBall;
import com.nhnacademy.canongame.worlds.World;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class BallWorldAppTest extends Application {

    private final double WIDTH = 800;
    private final double HEIGHT = 600;

    private World world;
    private Canvas canvas;
    private GraphicsContext gc;
    private Random random = new Random();

    private Label BallCountLabel;
    

   private boolean addMode = true; // true = 생성, false = 삭제

    public void start(Stage stage){
      
        canvas = new Canvas(WIDTH, HEIGHT);
         gc = canvas.getGraphicsContext2D();

        world = new World(WIDTH, HEIGHT);
        BallCountLabel = new Label("This World BallCount: " + world.getBallCount());
    

        createRandomBalls(5);

        draw();

        
        Button modeButton = new Button("Mode: ADD");

          modeButton.setOnAction(e -> {
        addMode = !addMode;
        modeButton.setText(addMode ? "Mode: ADD" : "Mode: DELETE");
        });

        canvas.setOnMouseClicked(event -> {
                if (addMode) {
                    handleMouseClick(event);   // 생성
                } else {
                    removeMouseClick(event);   // 삭제
                }
                updateBallCount();
                draw();
                });

                

        


        Pane root = new Pane();
        root.getChildren().addAll(canvas, modeButton ,BallCountLabel);
        
        BallCountLabel.setLayoutX(50);
        BallCountLabel.setLayoutY(30);
        modeButton.setLayoutX(WIDTH - 100);
        modeButton.setLayoutY(HEIGHT - 50);


        Scene scene = new Scene(root);
        scene.setOnKeyPressed(this::pushedClearBalls);
        stage.setTitle("World Draw Test - " + world.getBallCount() + " balls");
        stage.setScene(scene);
        stage.show();
    }

    private void createRandomBalls(int count){
        if(count < 0 ){
            throw new IllegalArgumentException();
        }

        for(int i = 0 ; i < count; i++){
        double radius = 5+ random.nextDouble() * 15;
        
        double x = radius + random.nextDouble() * (WIDTH -2 *radius);
        double y = radius + random.nextDouble() * (HEIGHT -2 *radius);

        double safeX = clamp(x, radius, WIDTH - radius);
        double safeY = clamp(y, radius, HEIGHT - radius);

        Color color = Color.color(random.nextDouble(),random.nextDouble(),random.nextDouble());

        PaintableBall bp = new PaintableBall(safeX,safeY,radius, color);
        world.add(bp);
        }
        
        
    }

    private void handleMouseClick(MouseEvent event){
        double x = event.getX();
        double y = event.getY();

        double radius = 10 + random.nextDouble() * 50;
        Color color = Color.color(random.nextDouble(),random.nextDouble(),random.nextDouble());
        
        
        double safeX = clamp(x, radius, WIDTH - radius);
        double safeY = clamp(y, radius, HEIGHT - radius);
        
        world.add(new PaintableBall(safeX, safeY, radius, color));
        updateBallCount();
        draw();
        
    }

    private void removeMouseClick(MouseEvent event){
        double x = event.getX();
        double y = event.getY();
        Ball m = new Ball(x,y , 1);

        List<Ball> balls = world.getBalls(); // 복사본
        
       for (Ball ball : balls) {
        if (ball.isColliding(m)) {
            world.remove(ball);
            break; // 하나만 지울 거면
            }
        }
        updateBallCount();
        draw();
    }

    private void pushedClearBalls(KeyEvent event){
        if(KeyCode.C == event.getCode()){
            world.clear();
            updateBallCount();
            draw();
        }

    }

    private static double clamp(double v, double min, double max) {
    return Math.max(min, Math.min(max, v));
    }

     private void draw() {
        // TODO: World의 draw 메서드 호출
        world.draw(gc);
    }

    private void updateBallCount() {
        BallCountLabel.setText("This World BallCount: " + world.getBallCount());
    }

    public static void main(String[] args){
        launch(args);
    }
}