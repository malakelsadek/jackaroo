package application;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Welcome to JavaFX!");
        Scene scene = new Scene(new StackPane(label), 640, 480);
        stage.setTitle("My JavaFX App");
        stage.setScene(scene);
        
        // Handle window closing
        stage.setOnCloseRequest(e -> {
            Platform.exit();
            System.exit(0);
        });
        
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
} 