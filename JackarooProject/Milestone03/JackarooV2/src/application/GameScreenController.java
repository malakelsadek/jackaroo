package application;

import java.util.ArrayList;

import model.card.Card;
import model.player.Marble;
import model.player.Player;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;

import java.io.IOException;
import java.lang.reflect.Field;

import engine.Game;
import engine.board.Cell;
import exception.GameException;
import exception.InvalidCardException;
import exception.InvalidMarbleException;


public class GameScreenController {
	
	///////////////// LAbELS /////////////////
	
	@FXML private Label playerName;
	@FXML private Label blueLabel;
	@FXML private Label yellowLabel;
	@FXML private Label greenLabel;
	@FXML private Label turnLabel;
	@FXML private ImageView firePit;
	
	//////////// GAME BUTTONS /////////////////
	
	@FXML private Button undo; // Deselect all 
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
	
	@FXML private ImageView green1, green2, green3, green4;
	@FXML private ImageView yellow1, yellow2, yellow3, yellow4;
	@FXML private ImageView blue1, blue2, blue3, blue4;
	

	///////////////////// ARRAYS //////////////////////////
	
	// Track
	private ArrayList<Button> trackButtons;
	private ArrayList<ImageView> trackImageView;
	
	// Safe zones
	private ArrayList<Button> safeZone0Buttons;
	private ArrayList<ImageView> safeZone0ImageView;
	private ArrayList<Button> safeZone1Buttons;
	private ArrayList<ImageView> safeZone1ImageView;
	private ArrayList<Button> safeZone2Buttons;
	private ArrayList<ImageView> safeZone2ImageView;
	private ArrayList<Button> safeZone3Buttons;
	private ArrayList<ImageView> safeZone3ImageView;
	
	// Home zones
	private ArrayList<Button> homeZone0Buttons;
	private ArrayList<ImageView> homeZone0ImageView;
	private ArrayList<Button> homeZone1Buttons;
	private ArrayList<ImageView> homeZone1ImageView;
	private ArrayList<Button> homeZone2Buttons;
	private ArrayList<ImageView> homeZone2ImageView;
	private ArrayList<Button> homeZone3Buttons;
	private ArrayList<ImageView> homeZone3ImageView;
	
	// Human cards
	private ArrayList<Button> humanHandButtons;
	private ArrayList<ImageView> humanHand;
	
	// CPU cards
	private ArrayList<ImageView> greenCards;
	private ArrayList<ImageView> yellowCards;
	private ArrayList<ImageView> blueCards;
	
	// Create a new game
	private Game game;
	
	@FXML
	private void initialize() {
		
		setGame();
		//updateGame();
		

		
		
		
		
		
		
		///////////// INITIALIZING BUTTONS & IMAGES ///////////////////// Maybe make them into methods 
		
		// Track
	    trackButtons = new ArrayList<>();
	    for (int i = 0; i < 100; i++) {
	        try {
	            Field field = getClass().getDeclaredField("c" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            trackButtons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	        
	    trackImageView = new ArrayList<>();
	    for (int i = 0; i < 100; i++) {
	        try {
	            Field field = getClass().getDeclaredField("i" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            trackImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    /////////////////////////////////////////////////////////
	    
	    
	    // Home zone 0
	    homeZone0Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hy" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            homeZone0Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    homeZone0ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hyi" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            homeZone0ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    
	    // Home zone 1
	    homeZone1Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hb" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            homeZone1Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    homeZone1ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hbi" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            homeZone1ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    
	    // Home zone 2
	    homeZone2Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hr" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            homeZone2Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    homeZone2ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hri" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            homeZone2ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    
	    // Home zone 3
	    homeZone3Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hg" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            homeZone3Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    homeZone3ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("hgi" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            homeZone3ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    //////////////////////////////////////////////////////
	    
	    // Safe zone 0
	    safeZone0Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sy" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            safeZone0Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    safeZone0ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("syi" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            safeZone0ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    
	    // Safe zone 1
	    safeZone1Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sb" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            safeZone1Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    safeZone1ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sbi" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            safeZone1ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    
	    // Safe zone 2
	    safeZone2Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sr" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            safeZone2Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    safeZone2ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sri" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            safeZone2ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    
	    // Safe zone 3
	    safeZone3Buttons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sg" + i);
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            safeZone3Buttons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	     
	    safeZone3ImageView = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("sgi" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            safeZone3ImageView.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    ///////////////////////////////////////////////////////////////
	    
	    humanHand = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	    	try {
	            Field field = getClass().getDeclaredField("cardslot" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            imageView.setMouseTransparent(true);
	            humanHand.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    humanHandButtons = new ArrayList<>();
	    for (int i = 0; i < 4; i++) {
	        try {
	            Field field = getClass().getDeclaredField("cardslot" + i + "button");
	            field.setAccessible(true);
	            Button button = (Button) field.get(this);
	            humanHandButtons.add(button);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	
	    
	    ///////////////////////////////////////////////////////////////
	    
	    greenCards = new ArrayList<>();
	    for (int i = 1; i <= 4; i++) {
	    	try {
	            Field field = getClass().getDeclaredField("green" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            greenCards.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    yellowCards = new ArrayList<>();
	    for (int i = 1; i <= 4; i++) {
	    	try {
	            Field field = getClass().getDeclaredField("yellow" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            yellowCards.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    blueCards = new ArrayList<>();
	    for (int i = 1; i <= 4; i++) {
	    	try {
	            Field field = getClass().getDeclaredField("blue" + i); 
	            field.setAccessible(true);
	            ImageView imageView = (ImageView) field.get(this);
	            blueCards.add(imageView);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    ///////////////////////////////////////////////////////////////
	    
	    
	    
		////////////////ACTION BUTTONS //////////////////
				
		undo.setOnMouseClicked(new EventHandler<Event>() {
		   @Override
		   public void handle(Event event) {
		       game.deselectAll();
		   }
		});
		
		endTurnButton.setOnMouseClicked(new EventHandler<Event>() {
		
			@Override
			public void handle(Event event) {
				Player p = game.getPlayers().get(0);
				
				if (p.getSelectedCard() == null) {
					
					int r = (int) (Math.random() * p.getHand().size());
					try {
						p.selectCard(p.getHand().get(r));
						
					} catch (InvalidCardException e) {
						
					}
				}
				game.endPlayerTurn();
				
				
				for (int j = 1; j < 4; j++) {
					if (game.canPlayTurn()) {
						try {
							game.playPlayerTurn();
						} catch(GameException e) {
							AlertBox.display("Error", e.getMessage());
						}
					}
					game.endPlayerTurn();
				}
			}
		});
		
	    for (int i = 0; i < trackButtons.size(); i++) {
		    final int index = i; 

		    trackButtons.get(i).setOnMouseClicked(new EventHandler<Event>() {
		        @Override
		        public void handle(Event event) {
		            Player p = game.getPlayers().get(0);

		            try {
		                p.selectMarble(game.getBoard().getTrack().get(index).getMarble());
		            } catch (InvalidMarbleException e) {
		                AlertBox.display("Error", e.getMessage());
		            }
		        }
		    });
		}
	    
	    for (int i = 0; i < humanHandButtons.size(); i++) {
		    final int index = i; 

		    humanHandButtons.get(i).setOnMouseClicked(new EventHandler<Event>() {
		        @Override
		        public void handle(Event event) {
		            Card c = game.getPlayers().get(0).getHand().get(index);

		            try {
		                game.getPlayers().get(0).selectCard(c);
		            } catch (Exception e) {
		                AlertBox.display("Error", e.getMessage());
		            }
		        }
		    });
		}
	    
	    updateGame();
	    
	    
	}
	

	
	

	
	
	
	public void setGame() {
		try {
			game = new Game(getPlayerName());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public String getPlayerName() {
		return playerName.getText();
	}
	
	public void setPlayerName(String name) {
        playerName.setText(name);
    }
	
	private String getImage(Marble m) {
	    if (m == null) {
	        return "empty.png";
	    }

	    switch (m.getColour()) {
	        case BLUE:
	            return "blue.png";
	        case GREEN:
	            return "green.png";
	        case RED:
	            return "red.png";
	        case YELLOW:
	            return "yellow.png";
	        default:
	            return null;
	    }
	}
	
	private String getCard(Card c) {
	    if (c == null) {
	        return "emptyCard.png";
	    }

	    switch (c.getName()) {
	        case "Ace":
	            return "ace.png";
	        case "Two":
	            return "two.png";
	        case "Three":
	            return "three.png";
	        case "Four":
	            return "four.png";
	        case "Five":
	            return "five.png";
	        case "Six":
	            return "six.png";
	        case "Seven":
	            return "seven.png";
	        case "Eight":
	            return "eight.png";
	        case "Nine":
	            return "nine.png";
	        case "Ten":
	            return "ten.png";
	        case "Jack":
	            return "jack.png";   
	        case "Queen":
	            return "queen.png";  
	        case "King":
	            return "king.png";  
	        case "Burner":
	            return "burner.png"; 
	        case "Saver":
	            return "saver.png";
	        default:
	            return null;
	    }
	}
	
	public void updateGame() {
		
		/////////////////////////// CLEARING EVERYTHING ///////////////////////////////////
		
		Image emptyImage = new Image(getClass().getResource("empty.png").toExternalForm());
		
		for (int i = 0; i < 100; i++) { 
			if (!trackImageView.get(i).getImage().equals("empty.png")) {
				trackImageView.get(i).setImage(emptyImage);
			}
		}
		
		/////////////////////////////////////
		
		for (int i = 0; i < 4; i++) { 
			if (!homeZone0ImageView.get(i).getImage().equals("empty.png")) {
				homeZone0ImageView.get(i).setImage(emptyImage);
			}
		}		
		for (int i = 0; i < 4; i++) { 
			if (!homeZone1ImageView.get(i).getImage().equals("empty.png")) {
				homeZone1ImageView.get(i).setImage(emptyImage);
			}
		}	
		for (int i = 0; i < 4; i++) { 
			if (!homeZone2ImageView.get(i).getImage().equals("empty.png")) {
				homeZone2ImageView.get(i).setImage(emptyImage);
			}
		}	
		for (int i = 0; i < 4; i++) { 
			if (!homeZone3ImageView.get(i).getImage().equals("empty.png")) {
				homeZone3ImageView.get(i).setImage(emptyImage);
			}
		}
		
		////////////////////////////////////
		
		for (int i = 0; i < 4; i++) { 
			if (!safeZone0ImageView.get(i).getImage().equals("empty.png")) {
				safeZone0ImageView.get(i).setImage(emptyImage);
			}
		}		
		for (int i = 0; i < 4; i++) { 
			if (!safeZone1ImageView.get(i).getImage().equals("empty.png")) {
				safeZone1ImageView.get(i).setImage(emptyImage);
			}
		}	
		for (int i = 0; i < 4; i++) { 
			if (!safeZone2ImageView.get(i).getImage().equals("empty.png")) {
				safeZone2ImageView.get(i).setImage(emptyImage);
			}
		}	
		for (int i = 0; i < 4; i++) { 
			if (!safeZone3ImageView.get(i).getImage().equals("empty.png")) {
				safeZone3ImageView.get(i).setImage(emptyImage);
			}
		}
		
		/////////////////////////////////
		
		Image emptyImage2 = new Image(getClass().getResource("emptyCard.png").toExternalForm());
		Image emptyImage3 = new Image(getClass().getResource("emptyCard2.png").toExternalForm());
		
		for (int i = 0; i < 4; i++) { // human
			if (!humanHand.get(i).getImage().equals("emptyCard.png")) {
				humanHand.get(i).setImage(emptyImage2);
			}
		}
		
		for (int i = 1; i <= 4; i++) { // green
			if (!greenCards.get(i).getImage().equals("emptyCard2.png")) {
				greenCards.get(i).setImage(emptyImage3);
			}
		}
		
		for (int i = 1; i <= 4; i++) { // yellow
			if (!yellowCards.get(i).getImage().equals("emptyCard.png")) {
				yellowCards.get(i).setImage(emptyImage2);
			}
		}
		
		for (int i = 1; i <= 4; i++) { // blue
			if (!blueCards.get(i).getImage().equals("emptyCard2.png")) {
				blueCards.get(i).setImage(emptyImage3);
			}
		}

		//////////////////////////////// UPDATING EVERYTHING /////////////////////////////////////
		
		for (int i = 0; i < 100; i++) { 
			
			Cell c = game.getBoard().getTrack().get(i);
			Image newImage = new Image(getClass().getResource(getImage(c.getMarble())).toExternalForm());
			
			trackImageView.get(i).setImage(newImage);
		}
		
		
		//////////////////////////////////////////////////////////////////////////
		
		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getPlayers().get(0).getMarbles().get(i);
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			homeZone0ImageView.get(i).setImage(newImage);		
		}
		
		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getPlayers().get(1).getMarbles().get(i);
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			homeZone1ImageView.get(i).setImage(newImage);		
		}
		
		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getPlayers().get(2).getMarbles().get(i);
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			homeZone2ImageView.get(i).setImage(newImage);		
		}
		
		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getPlayers().get(3).getMarbles().get(i);
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			homeZone3ImageView.get(i).setImage(newImage);		
		}
		
		//////////////////////////////////////////////////////////////////////////////////
		
		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getBoard().getSafeZones().get(0).getCells().get(i).getMarble();
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			safeZone0ImageView.get(i).setImage(newImage);		
		}
		
		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getBoard().getSafeZones().get(1).getCells().get(i).getMarble();
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			safeZone1ImageView.get(i).setImage(newImage);		
		}

		for (int i = 0; i < 4; i++) {
	
			Marble m = game.getBoard().getSafeZones().get(2).getCells().get(i).getMarble();
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
	
			safeZone2ImageView.get(i).setImage(newImage);		
		}

		for (int i = 0; i < 4; i++) {
			
			Marble m = game.getBoard().getSafeZones().get(3).getCells().get(i).getMarble();
			Image newImage = new Image(getClass().getResource(getImage(m)).toExternalForm());
			
			safeZone3ImageView.get(i).setImage(newImage);		
		}
		
		/////////////////////////////////////////////////////////////////////////////////////
		
		for (int i = 0; i < 4; i++) { 
			
			Card c = game.getPlayers().get(0).getHand().get(i);
			Image newImage = new Image(getClass().getResource(getCard(c)).toExternalForm());
			
			humanHand.get(i).setImage(newImage);		
		}
		
		////////////////////////////////////////////////////////////////////
		
		// Green cards size
		for (int i = 1; i <= 4; i++) { 
			
			int rc = greenCards.size();
			
			for (int j = 1; j <= (4 - rc) ; j-- ) {
				greenCards.get(j).setImage(null);
			}	
		}
		// Blue
		for (int i = 1; i <= 4; i++) { 
			
			int rc = blueCards.size();
			
			for (int j = 1; j <= (4 - rc) ; j-- ) {
				blueCards.get(j).setImage(null);
			}	
		}
		// Yellow
		for (int i = 1; i <= 4; i++) { 
	
			int rc = yellowCards.size();
			
			for (int j = 1; j <= (4 - rc) ; j-- ) {
				yellowCards.get(j).setImage(null);
			}	
		}
		
		
		///////////////////////////////////////////////////////////////
		
		turnLabel.setText("Turn: " +  game.getTurn());
		
		/////////////////////////////////////////////////////////////////
		
		
		if (game.getFirePit().size() > 0) {
			int lastCard = game.getFirePit().size() - 1;
			
			if (game.getFirePit().get(lastCard) != null ) {
				Card c = game.getFirePit().get(lastCard);
				Image newImage = new Image(getClass().getResource(getCard(c)).toExternalForm());
				
				firePit.setImage(newImage);				
			}
		}
		 
		//////////////////////////////////////////////////////////////////
	
	
	
	}
}



