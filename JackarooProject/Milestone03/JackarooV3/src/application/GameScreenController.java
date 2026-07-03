package application;

import java.util.ArrayList;

import model.Colour;
import model.card.Card;
import model.player.Marble;
import model.player.Player;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.util.Duration;

import java.io.IOException;

import javafx.scene.input.KeyCode; // Add this line
import engine.Game;
import engine.board.Cell;
import engine.board.SafeZone;
import exception.GameException;
import exception.InvalidCardException;
import exception.InvalidMarbleException;


public class GameScreenController {
	
	///////////////// LABELS /////////////////
	
	@FXML private Label playerName;
	@FXML private Label blueLabel;
	@FXML private Label yellowLabel;
	@FXML private Label greenLabel;
	@FXML private Label turnLabel;
	@FXML private Label currentPlayerLabel;
	@FXML private Label nextPlayerLabel;
	@FXML private ImageView firePit;
	
	//////////// GAME BUTTONS /////////////////
	
	@FXML private Button deselectAll; // De-select all 
	@FXML private Button endTurnButton;
	
	//////////// BUTTONS AND IMAGE VIEWS //////////////
	
	// Track cells buttons
	@FXML private Button
    c0, c1, c2, c3, c4, c5, c6, c7, c8, c9,
    c10, c11, c12, c13, c14, c15, c16, c17, c18, c19,
    c20, c21, c22, c23, c24, c25, c26, c27, c28, c29,
    c30, c31, c32, c33, c34, c35, c36, c37, c38, c39,
    c40, c41, c42, c43, c44, c45, c46, c47, c48, c49,
    c50, c51, c52, c53, c54, c55, c56, c57, c58, c59,
    c60, c61, c62, c63, c64, c65, c66, c67, c68, c69,
    c70, c71, c72, c73, c74, c75, c76, c77, c78, c79,
    c80, c81, c82, c83, c84, c85, c86, c87, c88, c89,
    c90, c91, c92, c93, c94, c95, c96, c97, c98, c99;
	
	// Track cell image views
	@FXML private ImageView
	i0, i1, i2, i3, i4, i5, i6, i7, i8, i9,
	i10, i11, i12, i13, i14, i15, i16, i17, i18, i19,
	i20, i21, i22, i23, i24, i25, i26, i27, i28, i29,
	i30, i31, i32, i33, i34, i35, i36, i37, i38, i39,
	i40, i41, i42, i43, i44, i45, i46, i47, i48, i49,
	i50, i51, i52, i53, i54, i55, i56, i57, i58, i59,
	i60, i61, i62, i63, i64, i65, i66, i67, i68, i69,
	i70, i71, i72, i73, i74, i75, i76, i77, i78, i79,
	i80, i81, i82, i83, i84, i85, i86, i87, i88, i89,
	i90, i91, i92, i93, i94, i95, i96, i97, i98, i99;	
	
	// Safe zone buttons 
	@FXML private Button
	sr0, sr1, sr2, sr3, sb0, sb1, sb2, sb3, 
	sy0, sy1, sy2, sy3, sg0, sg1, sg2, sg3;
	
	// Safe zone image views
	@FXML private ImageView
	sri0, sri1, sri2, sri3, sbi0, sbi1, sbi2, sbi3, 
	syi0, syi1, syi2, syi3, sgi0, sgi1, sgi2, sgi3;
	
	// Home zone buttons
	@FXML private Button
	hr0, hr1, hr2, hr3, hb0, hb1, hb2, hb3, 
	hy0, hy1, hy2, hy3, hg0, hg1, hg2, hg3;
	    
	// Home zone image views
	@FXML private ImageView
	hri0, hri1, hri2, hri3, hbi0, hbi1, hbi2, hbi3, 
	hyi0, hyi1, hyi2, hyi3, hgi0, hgi1, hgi2, hgi3;
	
	// HUman card buttons
	@FXML private Button
	cardslot0button,cardslot1button, cardslot2button, cardslot3button;
	
	// Human card image views
	@FXML private ImageView
	cardslot0,cardslot1, cardslot2, cardslot3;
	
	// Green card buttons
	@FXML  private ImageView 
	green1, green2, green3, green4;
	
	// Yellow card buttons
	@FXML  private ImageView 
	yellow1, yellow2, yellow3, yellow4;
		
	// BLue card buttons
	@FXML  private ImageView 
	blue1, blue2, blue3, blue4;	
	
	//@FXML private Label cpuThinkingLabel; // Add this to your FXML

	///////////////////// ARRAYS //////////////////////////
	
	// Track
	private ArrayList<Button> trackButtons = new ArrayList<>();
	private ArrayList<ImageView> trackImageView = new ArrayList<>();
	
	// Safe zones
	private ArrayList<Button> safeZone0Buttons = new ArrayList<>();
	private ArrayList<ImageView> safeZone0ImageView = new ArrayList<>();
	private ArrayList<Button> safeZone1Buttons = new ArrayList<>();
	private ArrayList<ImageView> safeZone1ImageView = new ArrayList<>();
	private ArrayList<Button> safeZone2Buttons = new ArrayList<>();
	private ArrayList<ImageView> safeZone2ImageView = new ArrayList<>();
	private ArrayList<Button> safeZone3Buttons = new ArrayList<>();
	private ArrayList<ImageView> safeZone3ImageView = new ArrayList<>();
	
	// Home zones
	private ArrayList<Button> homeZone0Buttons = new ArrayList<>();
	private ArrayList<ImageView> homeZone0ImageView = new ArrayList<>();
	private ArrayList<Button> homeZone1Buttons = new ArrayList<>();
	private ArrayList<ImageView> homeZone1ImageView = new ArrayList<>();
	private ArrayList<Button> homeZone2Buttons = new ArrayList<>();
	private ArrayList<ImageView> homeZone2ImageView = new ArrayList<>();
	private ArrayList<Button> homeZone3Buttons = new ArrayList<>();
	private ArrayList<ImageView> homeZone3ImageView = new ArrayList<>();
	
	// Human cards
	private ArrayList<Button> humanHandButtons = new ArrayList<>();
	private ArrayList<ImageView> humanHand = new ArrayList<>();
	
	// CPU cards
	private ArrayList<ImageView> greenCards = new ArrayList<>();
	private ArrayList<ImageView> yellowCards = new ArrayList<>();
	private ArrayList<ImageView> blueCards = new ArrayList<>();
	
	// Create a new game
	private Game game;
	
	// Create a container that houses all the components
	@FXML private AnchorPane Container; 

	
	//////////////////////////////////////////////////////////
	
	@FXML
	private void initialize() {
		Platform.runLater(() -> {
	        initializeGame();
	        
	        
	        // Track cell handlers
		    for (int i = 0; i < 100; i++) {
		    	int cell = i;
		    	ImageView b = trackImageView.get(i);
		    	b.setOnMouseClicked(event -> handleMarbleSelection(cell));
		    }
		    // Safe zone handler
		    for (int i = 0; i < 4; i++) {
		    	int cell = i;
		    	ImageView b = safeZone0ImageView.get(i);
		    	b.setOnMouseClicked(event -> handleSafeZoneSelection(cell));
		    }
		    
		    
		    deselectAll.setOnMouseClicked(event -> {
	            refreshAllSelections();
	        });
			
			// Card click handlers
		    cardslot0button.setOnMouseClicked(event -> handleCardSelection(0));
		    cardslot1button.setOnMouseClicked(event -> handleCardSelection(1));
		    cardslot2button.setOnMouseClicked(event -> handleCardSelection(2));
		    cardslot3button.setOnMouseClicked(event -> handleCardSelection(3));
		    
		    // End turn button
	        endTurnButton.setOnMouseClicked(event -> handleEndTurn());
	        
	        // Add key handler for 'F' key shortcut
	        Container.setOnKeyPressed(event -> {
	            if (event.getCode() == KeyCode.F) {
	            	System.out.println("You pressed F");
	                handleFieldMarbleShortcut();
	            }
	        });
	      
	        
	    });

		
		
		/////////////////// ANIMATIONS //////////////////////
		
		cardSelectAnimation(cardslot0);
		cardSelectAnimation(cardslot1);
		cardSelectAnimation(cardslot2);
		cardSelectAnimation(cardslot3);
		
	
	}

	
	
	/*private void handleSafeZoneSelection(int cell) {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/marbleSound.mp3");
	    sound.play();
		
	    try {
	    	Player humanPlayer = game.getPlayers().get(0); // Assuming human is index 0
	    	Colour currentPlayerColor = humanPlayer.getColour();
		    Marble marble = humanPlayer.getCells().get(cell).getMarble();
			// Get the currently selected card
	        Card selectedCard = humanPlayer.getSelectedCard();
	        
	        // Check if a card is selected
	        if (selectedCard == null) {
	            throw new InvalidMarbleException("Select a card first!");
	        }
	        
	        // Check if the card is Seven (7)
	        boolean isSevenCard = selectedCard.getName().equals("Seven");
			
	        if (marble != null) {
	            if (isSevenCard) {
	                game.selectMarble(marble);
	                System.out.println("Selected marble: " + marble);
	            }
	        } else {
	            throw new InvalidMarbleException("No marble selected!");
	        }
	        
	    } catch (GameException e) {
	    	AlertBox.display("Error", e.getMessage());
	    }
		
		
	} */
	
	private void handleSafeZoneSelection(int cell) {
	    AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/marbleSound.mp3");
	    sound.play();
	    
	    try {
	        Player humanPlayer = game.getPlayers().get(0);
	        Colour playerColour = humanPlayer.getColour();
	        
	        // Get the human player's safe zone
	        SafeZone playerSafeZone = null;
	        ArrayList<SafeZone> allSafeZones = game.getBoard().getSafeZones();

	        for (SafeZone sz : allSafeZones) {
	            if (sz.getColour() == playerColour) {
	                playerSafeZone = sz;
	                break;
	            }
	        }

	        if (playerSafeZone == null) {
	            throw new InvalidMarbleException("Safe zone not found");
	        }
	        
	        // Get the specific cell in the safe zone
	        Cell safeZoneCell = playerSafeZone.getCells().get(cell);
	        Marble marble = safeZoneCell.getMarble();

	        Card selectedCard = humanPlayer.getSelectedCard();
	        
	        if (selectedCard == null) {
	            throw new InvalidMarbleException("Select a card first!");
	        }
	        
	        if (marble != null) {
	            if (selectedCard.getName().equals("Seven")) {
	                game.selectMarble(marble);
	                System.out.println("Selected marble: " + marble);
	            }
	        } else {
	            throw new InvalidMarbleException("No marble in this safe zone cell!");
	        }
	        
	    } catch (GameException | IndexOutOfBoundsException e) {
	        AlertBox.display("Error", e.getMessage());
	    }
	}



	private void handleFieldMarbleShortcut() {
	    try {
	        Player humanPlayer = game.getPlayers().get(0); // Assuming human is index 0

	        // Check if player has Ace/King cards
	        if (!hasAceOrKing()) {
	            AlertBox.display("No Fielding Cards", "You need an Ace or King to field a marble!");
	            return;
	        }

	        // Automatically play the first Ace/King found
	        Card fieldingCard = findFirstAceOrKing(humanPlayer.getHand());
	        if (fieldingCard != null) {
	            humanPlayer.selectCard(fieldingCard);
	            game.fieldMarble(); // Call the fielding logic
	            game.endPlayerTurn();
	            updateGame(); // Refresh UI
	            playNextCPUTurn(); // Start CPU turns <-- ADD THIS LINE
	        }
	    } catch (GameException e) {
	        AlertBox.display("Error", e.getMessage());
	    }
	}

	// Helper method to find the first Ace/King
	private Card findFirstAceOrKing(ArrayList<Card> hand) {
	    return hand.stream()
	            .filter(card -> card.getName().equals("King") || card.getName().equals("Ace") )
	            .findFirst()
	            .orElse(null);
	}

	private void handleEndTurn() {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/buttonSound.mp3");
        sound.play();
        
        try {
	        Player currentPlayer = game.getPlayers().get(game.getCurrentPlayerIndex());
	        
	        // Check if player has no cards to play
	        if (currentPlayer.getHand().isEmpty()) {
	            AlertBox.display("Info", "No cards to play. Skipping turn.");
	            game.endPlayerTurn(); // Advance turn
	            updateGame();
	            playNextCPUTurn();
	            return;
	        }
	        
	        Card selectedCard = currentPlayer.getSelectedCard();
	
	        if (selectedCard != null && 
	                selectedCard.getName().equals("Seven") && 
	                currentPlayer.getSelectedMarbles().size() == 2) {
	                
	                // Show custom dialog
	                SplitDialog dialog = new SplitDialog();
	                dialog.showAndWait();
	                
	                int distance = dialog.getSplitDistance();
	                if (distance > 0) {  // Only if OK was clicked
	                    game.getBoard().setSplitDistance(distance);
	                }
	        }
	        
			if (selectedCard != null 
					&& !selectedCard.getName().equals("Ten") 
					&& !selectedCard.getName().equals("Queen")
					&& !hasAceOrKing() 
					&& hasNoMarblesOnTrack()) {
				currentPlayer.getHand().remove(selectedCard);
				System.err.println("Adding card to firepit...");
	            game.getFirePit().add(selectedCard);
	            System.err.println("Card added: " + game.getFirePit().get(game.getFirePit().size() - 1));
	            currentPlayer.deselectAll();
	            updateGame();
	            game.endPlayerTurn();
	            
	            playNextCPUTurn();
	            
	            return;
			}
			
			
			
			game.playPlayerTurn();
	        game.endPlayerTurn();
	        updateGame();
	        
	        
	        // Check for winner after human turn
	        Colour winnerColour = game.checkWin();
	        if (winnerColour != null) {
	            showWinAlert(winnerColour);
	            return;
	        }
	        
	        
	        playNextCPUTurn(); // Start CPU sequence
	        
        } catch (GameException e) {
        	 AlertBox.display("Error", e.getMessage());
        }
	}
	
	private void showWinAlert(Colour winnerColour) {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/winSound.mp3");
        sound.play();
		
	    // Find winner's name
	    String winnerName = "Unknown";
	    for(Player player : game.getPlayers()) {
	        if(player.getColour() == winnerColour) {
	            winnerName = player.getName();
	            break;
	        }
	    }
	    
	    AlertBox.display("Game Over", 
	        winnerName + " wins!\n" +
	        "All marbles reached the safe zone!");
	    
	    // Optional: Add code to reset game or exit
	    // Platform.exit();
	    // game = new Game(...);
	}
	
	private void playNextCPUTurn() {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/marbleSound.mp3");
        sound.play();
	    int currentIndex = game.getCurrentPlayerIndex();
	    
	    // Check if it's a CPU's turn (indices 1-3)
	    if (currentIndex >= 1 && currentIndex <= 3) {
	        PauseTransition pause = new PauseTransition(Duration.seconds(1));
	        pause.setOnFinished(e -> {
	            playCPUTurn(); // Play the current CPU's turn
	            updateGame();
	            
	            // Check for winner after CPU turn
                Colour winnerColour = game.checkWin();
                if (winnerColour != null) {
                    showWinAlert(winnerColour);
                    return;
                }
	            
	            playNextCPUTurn(); // Check again for next CPU
	        });
	        pause.play();
	    }
	} 
	
	/*private void playNextCPUTurn() {
	    AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/marbleSound.mp3");
	    sound.play();
	    int currentIndex = game.getCurrentPlayerIndex();
	    
	    if (currentIndex >= 1 && currentIndex <= 3) {
	        // Get CPU number (1-3)
	        int cpuNumber = currentIndex;
	        
	        // Setup countdown label
	        cpuThinkingLabel.setText("CPU " + cpuNumber + " is thinking... 2");
	        cpuThinkingLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: red;");
	        cpuThinkingLabel.setVisible(true);

	        // Create countdown timeline
	        Timeline countdown = new Timeline(
	            new KeyFrame(Duration.seconds(1), e -> {
	                String currentText = cpuThinkingLabel.getText();
	                int currentCount = Integer.parseInt(currentText.substring(currentText.length() - 1));
	                cpuThinkingLabel.setText("CPU " + cpuNumber + " is thinking... " + (currentCount - 1));
	            })
	        );
	        countdown.setCycleCount(2);

	        PauseTransition pause = new PauseTransition(Duration.seconds(2));
	        pause.setOnFinished(e -> {
	            countdown.stop();
	            cpuThinkingLabel.setVisible(false);
	            playCPUTurn();
	            updateGame();
	            playNextCPUTurn();
	        });
	        
	        countdown.play();
	        pause.play();
	    }
	}*/
	
	
	
	private void playCPUTurn() {
	    try {
	        Player currentCPU = game.getPlayers().get(game.getCurrentPlayerIndex());

	        // Check if CPU has no cards to play
	        if (currentCPU.getHand().isEmpty()) {
	            // Use Platform.runLater for UI operations
	            Platform.runLater(() -> {
	                AlertBox.display("CPU Skip", "CPU has no cards. Skipping turn.");
	            });
	            game.endPlayerTurn(); // Advance turn
	            Platform.runLater(() -> {
	                updateGame(); // Update UI on JavaFX thread
	            });
	            return;
	        }

	        // Play the CPU's turn
	        game.playPlayerTurn();
	        game.endPlayerTurn();

	        // Update UI after turn completion
	        Platform.runLater(() -> {
	            updateGame();
	        });

	    } catch (GameException e) {
	        // Show error alert on JavaFX thread
	        Platform.runLater(() -> {
	            AlertBox.display("CPU Error", e.getMessage());
	        });
	    }
	} 
	private boolean hasAceOrKing() {
	    Player humanPlayer = game.getPlayers().get(0);  // Assuming human is player 0
	    for (Card card : humanPlayer.getHand()) {
	        // Check card type using description text from your getCard() method
	        String desc = card.getDescription();
	        if (desc.contains("1 step forward") ||  // Ace description contains this
	            desc.contains("13 steps forward")) {  // King description contains this
	            return true;
	        }
	    }
	    return false;
	}
	
	private boolean hasNoMarblesOnTrack() {
	    Player currentPlayer = getCurrentPlayer();
	    for (Cell cell : game.getBoard().getTrack()) {
	        Marble marble = cell.getMarble();
	        if (marble != null && marble.getColour().equals(currentPlayer.getColour())) {
	            return false; // found one of current player's marbles on track
	        }
	    }
	    return true; // none found
	}


	
	private void handleCardSelection(int slot) {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/cardSound.mp3");
        sound.play();
        
        ArrayList<Player> players = game.getPlayers();
        int currentIndex = game.getCurrentPlayerIndex();
        Player currentPlayer = players.get(currentIndex);
        Card selectedCard = currentPlayer.getHand().get(slot);
        
        try {
			game.selectCard(selectedCard);
			System.out.println("Selected card: " + selectedCard);
		} catch (InvalidCardException e) {
			AlertBox.display("Error", e.getMessage());
			e.printStackTrace();
		}
	}

	/*private void handleMarbleSelection(int cell) {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/marbleSound.mp3");
        sound.play();
        
        Player currentPlayer = game.getPlayers().get(game.getCurrentPlayerIndex());
        Colour currentPlayerColor = currentPlayer.getColour();
        Marble marble = game.getBoard().getTrack().get(cell).getMarble();
        
        try {
	        if (marble != null && marble.getColour() == currentPlayerColor) {
	            game.selectMarble(marble);
	            System.out.println("Selected marble: " + marble);
	        } else {
	            throw new InvalidMarbleException("Select your own marbles!");
	        }
	    } catch (GameException e) {
	        AlertBox.display("Error", e.getMessage());
	    }
	}*/
	
	private void handleMarbleSelection(int cell) {
	    AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/marbleSound.mp3");
	    sound.play();
	    
	    Player currentPlayer = game.getPlayers().get(game.getCurrentPlayerIndex());
	    Colour currentPlayerColor = currentPlayer.getColour();
	    Marble marble = game.getBoard().getTrack().get(cell).getMarble();
	    
	    try {
	        // Get the currently selected card
	        Card selectedCard = currentPlayer.getSelectedCard();
	        
	        // Check if a card is selected
	        if (selectedCard == null) {
	            throw new InvalidMarbleException("Select a card first!");
	        }
	        
	        // Check if the card is Five (5), Seven (7), or Jack (11)
	        boolean isSpecialCard = isSpecialCard(selectedCard);
	        
	        if (marble != null) {
	            if (isSpecialCard) {
	                // Allow selecting ANY marble (including opponents')
	                game.selectMarble(marble);
	                System.out.println("Selected marble: " + marble);
	            } else {
	                // Restrict to own marbles
	                if (marble.getColour() != currentPlayerColor) {
	                    throw new InvalidMarbleException("You can only select your own marbles for this card!");
	                }
	                game.selectMarble(marble);
	                System.out.println("Selected marble: " + marble);
	            }
	        } else {
	            throw new InvalidMarbleException("No marble selected!");
	        }
	        
	    } catch (GameException e) {
	        AlertBox.display("Error", e.getMessage());
	    }
	}

	// Helper method to check if the card is Five/Seven/Jack
	private boolean isSpecialCard(Card card) {
	    // Assuming card codes: Five=5, Seven=7, Jack=11
	    String name = card.getName(); 
	    return name.equals("Five") || name.equals("Seven") || name.equals("Jack");
	}
	
	private void refreshAllSelections() {
		AudioClip sound = new AudioClip("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.sound.effects/buttonSound.mp3");
        sound.play();
        game.deselectAll();
	}
	
	//////////////////// HELPER METHODS /////////////////////////
	
	private void initializeGame() {
		setGame();
		
		setupTrackBindings();
		setupSZBindings();
		setupHZBindings();
		setupHumanHandBindings();
		setupCPUHandBindings();
		setupTurnLabel();
		setupCurrentPlayerLabel();
		setupNextPlayerLabel();
		setupFirePit();

		updateGame();
		
	}


	private void setupTrackBindings() {
	    trackButtons = new ArrayList<>();
	    trackImageView = new ArrayList<>();

	    for (int i = 0; i < 100; i++) { 
	        Button button = (Button) Container.lookup("#c" + i);
	        ImageView imageView = (ImageView) Container.lookup("#i" + i);

	        if (button != null) trackButtons.add(button);
	        if (imageView != null) trackImageView.add(imageView);
	    }
	}
	private void setupSZBindings() {
		safeZone0Buttons = new ArrayList<>();
		safeZone0ImageView = new ArrayList<>();
		safeZone1Buttons = new ArrayList<>();
		safeZone1ImageView = new ArrayList<>();
		safeZone2Buttons = new ArrayList<>();
		safeZone2ImageView = new ArrayList<>();
		safeZone3Buttons = new ArrayList<>();
		safeZone3ImageView = new ArrayList<>();
		
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#sr" + i);
	        ImageView imageView = (ImageView) Container.lookup("#sri" + i);

	        if (button != null) safeZone0Buttons.add(button);
	        if (imageView != null) safeZone0ImageView.add(imageView);
	    }
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#sy" + i);
	        ImageView imageView = (ImageView) Container.lookup("#syi" + i);

	        if (button != null) safeZone1Buttons.add(button);
	        if (imageView != null) safeZone1ImageView.add(imageView);
	    }
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#sb" + i);
	        ImageView imageView = (ImageView) Container.lookup("#sbi" + i);

	        if (button != null) safeZone2Buttons.add(button);
	        if (imageView != null) safeZone2ImageView.add(imageView);
	    }
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#sg" + i);
	        ImageView imageView = (ImageView) Container.lookup("#sgi" + i);

	        if (button != null) safeZone3Buttons.add(button);
	        if (imageView != null) safeZone3ImageView.add(imageView);
	    }	
	}	
	private void setupHZBindings() {
		homeZone0Buttons = new ArrayList<>();
		homeZone0ImageView = new ArrayList<>();
		homeZone1Buttons = new ArrayList<>();
		homeZone1ImageView = new ArrayList<>();
		homeZone2Buttons = new ArrayList<>();
		homeZone2ImageView = new ArrayList<>();
		homeZone3Buttons = new ArrayList<>();
		homeZone3ImageView = new ArrayList<>();
		
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#hr" + i);
	        ImageView imageView = (ImageView) Container.lookup("#hri" + i);

	        if (button != null) homeZone0Buttons.add(button);
	        if (imageView != null) homeZone0ImageView.add(imageView);
	    }
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#hy" + i);
	        ImageView imageView = (ImageView) Container.lookup("#hyi" + i);

	        if (button != null) homeZone1Buttons.add(button);
	        if (imageView != null) homeZone1ImageView.add(imageView);
	    }
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#hb" + i);
	        ImageView imageView = (ImageView) Container.lookup("#hbi" + i);

	        if (button != null) homeZone2Buttons.add(button);
	        if (imageView != null) homeZone2ImageView.add(imageView);
	    }
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#hg" + i);
	        ImageView imageView = (ImageView) Container.lookup("#hgi" + i);

	        if (button != null) homeZone3Buttons.add(button);
	        if (imageView != null) homeZone3ImageView.add(imageView);
	    }
	}
	private void setupHumanHandBindings() {
		humanHandButtons = new ArrayList<>();
		humanHand = new ArrayList<>();
		
		for (int i = 0; i < 4; i++) { 
	        Button button = (Button) Container.lookup("#cardslot" + i + "button");
	        ImageView imageView = (ImageView) Container.lookup("#cardslot" + i);

	        if (button != null) humanHandButtons.add(button);
	        if (imageView != null) humanHand.add(imageView);
	    }
	}
	private void setupCPUHandBindings() {
		greenCards = new ArrayList<>();
		yellowCards = new ArrayList<>();
		blueCards = new ArrayList<>();
		
		for (int i = 1; i <= 4; i++) { 
	        ImageView imageView = (ImageView) Container.lookup("#green" + i);
	        if (imageView != null) greenCards.add(imageView);
	    }
		for (int i = 1; i <= 4; i++) { 
	        ImageView imageView = (ImageView) Container.lookup("#yellow" + i);
	        if (imageView != null) yellowCards.add(imageView);
	    }
		for (int i = 1; i <= 4; i++) { 
	        ImageView imageView = (ImageView) Container.lookup("#blue" + i);
	        if (imageView != null) blueCards.add(imageView);
	    }
	}
	private void setupTurnLabel() {
		turnLabel.setText("TURN: " + game.getTurn());
	}
	private void setupCurrentPlayerLabel() {
		currentPlayerLabel.setText("CURRENT PLAYER: " + game.getCurrentPlayerIndex());
	}
	private void setupNextPlayerLabel() {
		nextPlayerLabel.setText("NEXT PLAYER: " + (game.getCurrentPlayerIndex() + 1) % 4);
	}
	private void setupFirePit() {
		if (game.getFirePit().size() > 0) {
			int lastPlayedCard = game.getFirePit().size() - 1;
			
			// Bug in milestone 1
			if (game.getFirePit().get(lastPlayedCard) != null) {
				firePit.setImage(new Image(getClass().getResource(getCard(game.getFirePit().get(lastPlayedCard))).toExternalForm()));
			}
		}
	}


	
	/////////////////////////////////////////////////////////////
	
	private void updateGame() {
		updateTrackUI();
		updateSafeZoneUI();
		updateHomeZoneUI();
		updateHumanHandUI();
		updateCPUHandUI();
		updateTurnLabelUI();
		updateCurrentPlayerLabelUI();
		updateNextPlayerLabelUI();
		updateFirePitUI();
	}


	private void updateTrackUI() {
	    for (int i = 0; i < trackImageView.size(); i++) {
	        Cell cell = game.getBoard().getTrack().get(i);
	        Image image;
	        
	        if (cell.getMarble() != null) {
	            image = new Image(getImage(cell.getMarble()));
	        } else {
	            image = new Image(getImage(null)); // Explicit empty image
	        }
	        
	        trackImageView.get(i).setImage(image);
	        
	        // Optional: Add debug logging
	        
	        System.out.printf(
	                "Cell %02d: %-6s %s\n",
	                i,
	                (cell.getMarble() != null ? cell.getMarble().getColour() : "Empty"),
	                (cell.getMarble() != null ? "(Marble)" : "")
	            );
	    }
	} 
	private void updateSafeZoneUI() {
	    for (int i = 0; i < safeZone0Buttons.size(); i++) {
	        Cell cell = game.getBoard().getSafeZones().get(0).getCells().get(i);
	        Image image = new Image(getImage(cell.getMarble()));
	        safeZone0ImageView.get(i).setImage(image);
	    }
	    for (int i = 0; i < safeZone1Buttons.size(); i++) {
	        Cell cell = game.getBoard().getSafeZones().get(1).getCells().get(i);
	        Image image = new Image(getImage(cell.getMarble()));
	        safeZone1ImageView.get(i).setImage(image);
	    }
	    for (int i = 0; i < safeZone2Buttons.size(); i++) {
	        Cell cell = game.getBoard().getSafeZones().get(2).getCells().get(i);
	        Image image = new Image(getImage(cell.getMarble()));
	        safeZone2ImageView.get(i).setImage(image);
	    }
	    for (int i = 0; i < safeZone3Buttons.size(); i++) {
	        Cell cell = game.getBoard().getSafeZones().get(3).getCells().get(i);
	        Image image = new Image(getImage(cell.getMarble()));
	        safeZone3ImageView.get(i).setImage(image);
	    }
	}
	private void updateHomeZoneUI() {
	    updatePlayerHomeZoneUI(0, homeZone0ImageView); // Human player (index 0)
	    updatePlayerHomeZoneUI(1, homeZone1ImageView); // CPU players
	    updatePlayerHomeZoneUI(2, homeZone2ImageView);
	    updatePlayerHomeZoneUI(3, homeZone3ImageView);
	}
	private void updatePlayerHomeZoneUI(int playerIndex, ArrayList<ImageView> zoneViews) {
	    Player player = game.getPlayers().get(playerIndex);
	    ArrayList<Marble> marbles = player.getMarbles();
	    
	    for (int i = 0; i < zoneViews.size(); i++) {
	        Image image;
	        if (i < marbles.size()) {
	            image = new Image(getImage(marbles.get(i)));
	        } else {
	            image = new Image(getImage(null)); // Empty slot
	        }
	        zoneViews.get(i).setImage(image);
	    }
	} 
	private void updateHumanHandUI() {
	    try {
	        // 1. Validate game state
	        if (game == null || game.getPlayers().isEmpty()) {
	            System.err.println("Game not initialized properly");
	            return;
	        }

	        // 2. Get human player and hand
	        Player humanPlayer = game.getPlayers().get(0);
	        ArrayList<Card> currentHand = humanPlayer.getHand();

	        // 3. Verify UI components
	        if (humanHand == null || humanHand.size() < currentHand.size()) {
	            System.err.println("UI components not initialized properly");
	            return;
	        }
	        
	        // 4. Update each card slot
	        Platform.runLater(() -> {
	            for (int i = 0; i < humanHand.size(); i++) {
	                try {
	                    if (i < currentHand.size() && currentHand.get(i) != null) {
	                        String imagePath = getCard(currentHand.get(i));
	                        System.out.println("Updating slot " + i + " with: " + imagePath); // Debug
	                        Image cardImage = new Image(imagePath);
	                        humanHand.get(i).setImage(cardImage);
	                    } else {
	                        humanHand.get(i).setImage(null); // Clear empty slots
	                    }
	                } catch (Exception e) {
	                    System.err.println("Error updating card slot " + i + ": " + e.getMessage());
	                    humanHand.get(i).setImage(null);
	                }
	            }
	        });
	    } catch (Exception e) {
	        System.err.println("Critical error in updateHumanHandUI: " + e.getMessage());
	    }
	}
	/*private void updateCPUHandUI() {
		for (int i = 0; i < greenCards.size(); i++) {
			Image image = new Image("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/backWest.png");
			greenCards.get(i).setImage(image);
		}
		for (int i = 0; i < yellowCards.size(); i++) {
			Image image = new Image("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/backNorth.png");
			yellowCards.get(i).setImage(image);
		}
		for (int i = 0; i < blueCards.size(); i++) {
			Image image = new Image("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/backEast.png");
			blueCards.get(i).setImage(image);
		}
	} */
	private void updateCPUHandUI() {
	    try {
	        // CPU 1 (index1) -> West (greenCards in code, but represents West position)
	        Player cpuWest = game.getPlayers().get(1);
	        updateCPUHandSlot(cpuWest.getHand(), greenCards, "backNorth.png");

	        // CPU 2 (index2) -> North (yellowCards in code, North position)
	        Player cpuNorth = game.getPlayers().get(2);
	        updateCPUHandSlot(cpuNorth.getHand(), yellowCards, "backEast.png");

	        // CPU 3 (index3) -> East (blueCards in code, East position)
	        Player cpuEast = game.getPlayers().get(3);
	        updateCPUHandSlot(cpuEast.getHand(), blueCards, "backWest.png");
	    } catch (Exception e) {
	        System.err.println("Error updating CPU hands: " + e.getMessage());
	    }
	}
	private void updateCPUHandSlot(ArrayList<Card> cpuHand, ArrayList<ImageView> cardSlots, String backImage) {
	    Platform.runLater(() -> {
	        for (int i = 0; i < cardSlots.size(); i++) {
	            if (i < cpuHand.size()) {
	                // Show card back if the slot has a card
	                Image image = new Image("file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/" + backImage);
	                cardSlots.get(i).setImage(image);
	            } else {
	                // Clear slot if no card exists
	                cardSlots.get(i).setImage(null);
	            }
	        }
	    });
	}
	private void updateTurnLabelUI() {
		turnLabel.setText("TURN: " + game.getTurn());
	}
	private void updateCurrentPlayerLabelUI() {
		currentPlayerLabel.setText("CURRENT PLAYER: " + game.getCurrentPlayerIndex());
	}
	private void updateNextPlayerLabelUI() {
		nextPlayerLabel.setText("NEXT PLAYER: " + (game.getCurrentPlayerIndex() + 1) % 4);
	}
	private void updateFirePitUI() {
		if (game.getFirePit().size() > 0) {
			int lastPlayedCard = game.getFirePit().size() - 1;
			
			// Bug in milestone 1
			if (game.getFirePit().get(lastPlayedCard) != null) {
				
				Image image = new Image(getCard(game.getFirePit().get(lastPlayedCard)));
				firePit.setImage(image);
			}
		}
	}


	/////////////////////////////////////////////////////////////

	public void setPlayerName(String name) {
        playerName.setText(name);
    }
	private String getImage(Marble m) {
	    if (m == null) {
	        return "file:C:/Users/elsad/OneDrive/Desktop/empty.png";
	    }

	    switch (m.getColour()) {
	        case BLUE:
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.marbles/blue.png";
	        case GREEN:
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.marbles/green.png";
	        case RED:
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.marbles/red.png";
	        case YELLOW:
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.marbles/yellow.png";
	        default:
	            return null;
	    }
	}
	private String getCard(Card c) {
		
	    if (c == null) {
	        return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/emptyCard.png";
	    }
	    
	    switch (c.getName()) {
	        case "Ace":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/ace.png";
	        case "Two":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/two.png";
	        case "Three":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/three.png";
	        case "Four":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/four.png";
	        case "Five":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/five.png";
	        case "Six":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/six.png";
	        case "Seven":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/seven.png";
	        case "Eight":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/eight.png";
	        case "Nine":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/nine.png";
	        case "Ten":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/ten.png";
	        case "Jack":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/jack.png";   
	        case "Queen":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/queen.png";  
	        case "King":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/king.png";  
	        case "MarbleBurner":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/burner.png"; 
	        case "MarbleSaver":
	            return "file:C:/Users/elsad/OneDrive/Desktop/jackaroo.cards/saver.png";
	        default:
	            return null;
	    }
	}
	public String getPlayerName() {
		return playerName.getText();
	}
	public void setGame() {
		try {
			game = new Game(getPlayerName());	
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public void cardSelectAnimation(ImageView iv) {
		iv.setOnMouseEntered(event -> {
		    ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(300), iv);
		    scaleTransition.setToX(1.25); // Enlarge width
		    scaleTransition.setToY(1.25); // Enlarge height
		    scaleTransition.play();
		});

		iv.setOnMouseExited(event -> {
		    ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(300), iv);
		    scaleTransition.setToX(1.0); // Restore original size
		    scaleTransition.setToY(1.0);
		    scaleTransition.play();
		});
	}	
	public void applyDimBlurEffect() {
		ImageView db = new ImageView("C:/Users/elsad/OneDrive/Desktop/darkBackground.png");
		db.setVisible(true); 
		db.setMouseTransparent(false); 
		db.setOpacity(0.65);
		
		setUpChoices(Container);
	}
	public void setUpChoices(AnchorPane rootPane) {
	    // Create Label
	    Label titleLabel = new Label("Select an action:");
	    titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #333333;");

	    // Create Buttons
	    Button c1 = new Button("Option 1");
	    Button c2 = new Button("Option 2");

	    // Style the buttons
	    c1.setStyle("-fx-font-size: 16px; -fx-background-color: #0077cc; -fx-text-fill: white; -fx-padding: 10px 20px;");
	    c2.setStyle("-fx-font-size: 16px; -fx-background-color: #ff5722; -fx-text-fill: white; -fx-padding: 10px 20px;");

	    // Arrange Label and Buttons inside VBox (spacing = 20px)
	    VBox layout = new VBox(20);
	    layout.getChildren().addAll(titleLabel, c1, c2);
	    layout.setStyle("-fx-alignment: center; -fx-padding: 20px;");

	    // Add the layout dynamically to the existing scene
	    rootPane.getChildren().add(layout);
	}
	public Player getCurrentPlayer() {
	    return game.getPlayers().get(game.getCurrentPlayerIndex());
	}
	
}



