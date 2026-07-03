package application;

import java.io.IOException;

import com.sun.javafx.geom.Rectangle;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {
    private static Stage primaryStage; // Static reference to switch scenes easily

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        
        stage.setTitle("Jackaroo");      
        Image icon = new Image("jackaroo.icon.png");
        stage.getIcons().add(icon);
        
        switchToStartScreen();
    }

    public static void switchToStartScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("StartScreen.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
            
            //GameScreenController controllerGame = loader.getController();
            StartScreenController controllerStart = loader.getController();
            //String name = controllerGame.getPlayerName();
            //controllerGame.setPlayerName(name);
            controllerStart.setUpKeyHandler(scene);
            
            
            primaryStage.show();
            
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void switchToGameScreen(String playerName) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("GameScreen.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            
            // Retrieve the controller AFTER loading the root
            GameScreenController controllerGame = loader.getController();
            controllerGame.setPlayerName(playerName);

            primaryStage.centerOnScreen();
            
            
            
            //System.out.println("Scene Width: " + primaryStage.getScene().getWidth());
            //System.out.println("Scene Height: " + primaryStage.getScene().getHeight());
            //System.out.println("Stage Width: " + primaryStage.getWidth());
            //System.out.println("Stage Height: " + primaryStage.getHeight());
            
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        launch(args);
    }
}
