package application;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class StartScreenController {

	@FXML private TextField field;
	@FXML private Button startGame;
	
	@FXML
    private void handleStartGame(ActionEvent event) {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/buttonSound.mp3");
        sound.play();
        String playerName = field.getText().trim().toUpperCase();
        if (playerName.isEmpty()) {
            AlertBox.display("Invalid Name","Please enter a name!");
        } else {
            Main.switchToGameScreen(playerName);
        }   
    }
	
	public void setUpKeyHandler(Scene scene) {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/buttonSound.mp3");
        sound.play();
	    scene.setOnKeyPressed(event -> {
	        if (event.getCode() == KeyCode.ENTER) {
	            String currentPlayerName = field.getText().trim().toUpperCase(); // Get the current text each time
	            if (currentPlayerName.isEmpty()) {
	                AlertBox.display("Invalid Name", "Please enter a name!");
	            } else {
	                Main.switchToGameScreen(currentPlayerName);
	            }
	        }
	    });
	}
	
	
		
	
	
}
