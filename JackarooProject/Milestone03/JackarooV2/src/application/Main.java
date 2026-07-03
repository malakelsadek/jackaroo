package application;

import java.io.IOException;

import engine.Game;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


public class Main extends Application {
	
	// Start screen components
	@FXML
	private Button startGame;
	@FXML
	private TextField field;
	@FXML
	private Button undo;
	
	
	
	@Override
    public void start(Stage primaryStage) {
        try {
			// Start screen
        	AnchorPane root = new AnchorPane();
            Scene startScreen = new Scene(root, 750, 350);
            primaryStage.setScene(startScreen);  
            primaryStage.centerOnScreen();
            primaryStage.show(); 
        	
            
            // Game icon and window title
            primaryStage.setTitle("Jackaroo");      
            Image icon = new Image("jackaroo.icon.png");
            primaryStage.getIcons().add(icon);
            
            
            // Start screen components
            double centerX = startScreen.getWidth() / 2;
            double centerY = startScreen.getHeight() / 2;
       
            startGame = new Button("Start Game!");
            startGame.setLayoutX(centerX - 75);
            startGame.setLayoutY(centerY);
            startGame.setPrefSize(150, 50);
            root.getChildren().add(startGame);
            
            field = new TextField();
            field.setPromptText("Enter your name");;
            field.setLayoutX(centerX - 125);
            field.setLayoutY(centerY - 100);
            field.setPrefSize(250, 25);
            root.getChildren().add(field); 
            
            
            // Buttons
            startGame.setOnMouseClicked(new EventHandler<Event>(){
            	
				@Override
				public void handle(Event event) {
					if (event.getSource() == startGame) {
						if (field.getText().equals("")) {
							AlertBox.display("Invalid Name", "Please enter your name to continue.");
							
						} else {
							try {
								// Open game screen
							    FXMLLoader loader = new FXMLLoader(getClass().getResource("GameScreen.fxml"));
							    AnchorPane root2 = loader.load();
							    Scene gameScreen = new Scene(root2);
							    gameScreen.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
								primaryStage.setScene(gameScreen);
								primaryStage.centerOnScreen();
								
								// Get the controller of the game screen
								GameScreenController GSController = loader.getController();
								// Initialize player name
								GSController.setPlayerName(field.getText());

								
								primaryStage.show();
							} catch (IOException e1) {
							    e1.printStackTrace();
								}  
							}
						}
					}
				
					
				
				
				
            	}
            );
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
        
    }

}





/* public void handle3(Event event) {
if (event.getSource() == startGame) {
	if (field.getText().equals("")) {
		 //Alert a = new Alert("Invalid name");
	} else {
		try {
		    FXMLLoader loader = new FXMLLoader(getClass().getResource("GameScreen.fxml"));
		    AnchorPane root2 = loader.load();
		    Scene gameScreen = new Scene(root2);
			primaryStage.setScene(gameScreen);
			Stage currentStage = (Stage) field.getScene().getWindow();
		    currentStage.close();  // Close the start screen
			primaryStage.show();
		} catch (IOException e1) {
		    e1.printStackTrace();
		}

        
	}
} else if (event.getSource() == field) {
	
}


} */

/* @Override
public void handle(ActionEvent event) {
// TODO Auto-generated method stub

}*/
		// String playerName = playerNameField.getText().trim();  // Get the input and trim any extra spaces

		/*if (playerNameField == null) {
		        System.out.println("playerNameField is null!");
		   } else {
		        String playerName = playerNameField.getText().trim();  // Get the input and trim any extra spaces
		        System.out.println("Player name: " + playerName);
		}
		
		FXMLLoader loader = new FXMLLoader(getClass().getResource("GameScreen.fxml"));
	    Parent root = loader.load();

	    Stage currentStage = (Stage) playerNameField.getScene().getWindow();
	    currentStage.close();  // Close the start screen

	    Stage game = new Stage();
	    game.setScene(new Scene(root));
	    game.show(); */
