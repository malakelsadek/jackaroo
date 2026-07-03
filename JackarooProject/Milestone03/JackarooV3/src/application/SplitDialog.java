package application;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class SplitDialog extends Stage {
    private int splitDistance = 3;
    
    public SplitDialog() {
        this.setTitle("Split Seven Steps");
        
        // Create slider
        Slider slider = new Slider(1, 6, 3);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(1);
        slider.setBlockIncrement(1);
        slider.setSnapToTicks(true);
        
        // Labels
        Label firstLabel = new Label("First marble: 3 steps");
        Label secondLabel = new Label("Second marble: 4 steps");
        
        // Update labels
        slider.valueProperty().addListener((obs, oldVal, newVal) -> {
            splitDistance = newVal.intValue();
            firstLabel.setText("First marble: " + splitDistance + " steps");
            secondLabel.setText("Second marble: " + (7 - splitDistance) + " steps");
        });
        
        // Buttons
        Button okButton = new Button("OK");
        okButton.setOnAction(e -> this.close());
        
        Button cancelButton = new Button("Cancel");
        cancelButton.setOnAction(e -> {
            splitDistance = -1;
            this.close();
        });
        
        // Layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
            firstLabel,
            slider,
            secondLabel,
            new HBox(10, okButton, cancelButton)
        );
        
        this.setScene(new Scene(root, 300, 200));
    }
    
    public int getSplitDistance() {
        return splitDistance;
    }
}