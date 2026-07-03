package application;

import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.AudioClip;
import javafx.geometry.*;

public class AlertBox {

    public static void display(String title, String message) {
    	AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/alertSound.mp3");
        sound.play();
        
        Stage window = new Stage();

        // Block events to other windows until this one is closed
        window.initModality(Modality.APPLICATION_MODAL);
        window.setTitle(title);
        window.setMinWidth(300);

        Label label = new Label(message);
        label.setWrapText(true);
        Button closeButton = new Button("OK");
        closeButton.setOnAction(e -> window.close());

        VBox layout = new VBox(10);
        layout.getChildren().addAll(label, closeButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(10));

        Scene scene = new Scene(layout);
        window.setScene(scene);
        window.showAndWait();
        
        
    }
}
