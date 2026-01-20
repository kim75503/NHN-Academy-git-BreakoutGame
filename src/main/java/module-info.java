module com.nhnacademy {
    
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.nhnacademy to javafx.fxml;

    exports com.nhnacademy;

     // BreakoutGame(Application) 패키지를 JavaFX가 접근 가능하게
    exports com.nhnacademy.canongame.breakoutgame;
    opens com.nhnacademy.canongame.breakoutgame to javafx.graphics;


     opens com.nhnacademy.demo to javafx.fxml;
    exports com.nhnacademy.demo;
   
}