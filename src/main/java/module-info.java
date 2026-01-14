module com.nhnacademy {
    
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    requires static lombok;  

    opens com.nhnacademy to javafx.fxml;

    exports com.nhnacademy;

     opens com.nhnacademy.demo to javafx.fxml;
    exports com.nhnacademy.demo;
   
}