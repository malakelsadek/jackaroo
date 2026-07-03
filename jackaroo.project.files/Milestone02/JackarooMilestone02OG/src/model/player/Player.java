package model.player;

import java.util.ArrayList;
import java.util.Collections;

import engine.Game;
import engine.board.Board;
import engine.board.BoardManager;
import exception.GameException;
import exception.InvalidCardException;
import exception.InvalidMarbleException;
import model.Colour;
import model.card.Card;

public class Player {

	private final String name;
	private final Colour colour;
	private ArrayList<Card> hand;
	private final ArrayList<Marble> marbles;
	private Card selectedCard;
	private final ArrayList<Marble> selectedMarbles;

	public ArrayList<Card> getHand() {
		return hand;
	}

	public void setHand(ArrayList<Card> hand) {
		this.hand = hand;
	}

	public String getName() {
		return name;
	}

	public Colour getColour() {
		return colour;
	}

	public ArrayList<Marble> getMarbles() {
		return marbles;
	}

	public Card getSelectedCard() {
		return selectedCard;
	}

	public Player(String name, Colour colour) {
		this.name = name;
		this.colour = colour;
		hand = new ArrayList<Card>();
		selectedMarbles = new ArrayList<Marble>();
		marbles = new ArrayList<Marble>();

		for (int i = 0; i < 4; i++) {
			marbles.add(new Marble(colour));
		}

	}
	
	// methods
	
	public void regainMarble(Marble marble) {
	    marbles.add(marble);
	}
	
	public Marble getOneMarble() {
	    if (!marbles.isEmpty()) {
	        return marbles.get(0);
	    } else {
	        return null;
	    }
	}
	
	public void selectCard(Card card) throws InvalidCardException {
	    boolean flag = false;

	    for (int i = 0; i < hand.size(); i++) {
	        if (hand.get(i).equals(card)) {
	            selectedCard = card;
	            flag = true;
	        }
	    }

	    if (!flag) { // This ensures the exception is thrown only when no match is found
	        throw new InvalidCardException();
	    }
	}
	
	
	public void selectMarble(Marble marble) throws InvalidMarbleException {
		
	    if (selectedMarbles.size() >= 2) {
	        throw new InvalidMarbleException("Can not select more than two marbles.");
	    }
	    
	    if (selectedMarbles.contains(marble)) {
	    	return;
	    }
	    
	    selectedMarbles.add(marble);
	}
	
	public void deselectAll() {
	    selectedCard = null;
	    selectedMarbles.clear();
	}
	

	public void play() throws GameException {
	    
		if (selectedCard == null) {
	        throw new InvalidCardException("No card selected.");
	    }
	    if (selectedMarbles == null) {
	        throw new InvalidMarbleException("Marble selection list is null");
	    }
	    
	    

	    if (selectedCard.getName().toUpperCase().equals("JACK")) {
	        if (selectedMarbles.size() != 2) {
	            throw new InvalidMarbleException("Jack requires exactly 2 marbles.");
	        }
	        if ((selectedMarbles.get(0).getColour() == this.colour &&
	             selectedMarbles.get(1).getColour() == this.colour) ||
	            (selectedMarbles.get(0).getColour() != this.colour &&
	             selectedMarbles.get(1).getColour() != this.colour)) {
	            throw new InvalidMarbleException("Wrong marble colour for the selected marble.");
	        }
	    } else if (selectedCard.getName().toUpperCase().equals("SEVEN")) {
	        if (selectedMarbles.size() != 2) {
	            throw new InvalidMarbleException("Seven requires exactly 2 marbles.");
	        }
	        if (selectedMarbles.get(0).getColour() != this.colour &&
	            selectedMarbles.get(1).getColour() != this.colour) {
	            throw new InvalidMarbleException("Wrong marble colour for the selected marble.");
	        }
	    } else {
	        if (!selectedCard.validateMarbleColours(selectedMarbles)) {
	            throw new InvalidMarbleException("Wrong marble colour for the selected marble.");
	        }
	        if (!selectedCard.validateMarbleSize(selectedMarbles)) {
	            throw new InvalidMarbleException("Wrong marble size for the selected marble.");
	        }
	    }

	    ArrayList<Marble> actionableMarbles = ((Board) selectedCard.getBoardManager()).getActionableMarbles();
	    ArrayList<Integer> counts = new ArrayList<>();

	    for (int i = 0; i < 3; i++) {
	        if (actionableMarbles.size() >= i) {
	            ArrayList<Marble> testMarbles = new ArrayList<>();
	            for (int j = 0; j < i; j++) {
	                testMarbles.add(actionableMarbles.get(j));
	            }

	            if (selectedCard.validateMarbleSize(testMarbles)) {
	                counts.add(i);
	            }
	        }
	    }

	    Collections.shuffle(counts);

	    for (int count : counts) {
	        if (count == 0) {
	            try {
	                selectedCard.act(new ArrayList<>());
	                return;
	            } catch (Exception e) {
	                // Handle exception if needed
	            }
	        } else if (count == 1) {
	            Collections.shuffle(actionableMarbles);
	            for (Marble marble : actionableMarbles) {
	                ArrayList<Marble> toSend = new ArrayList<>();
	                toSend.add(marble);
	                if (selectedCard.validateMarbleColours(toSend)) {
	                    try {
	                        selectedCard.act(toSend);
	                        return;
	                    } catch (Exception e) {
	                        // Handle exception if needed
	                    }
	                }
	            }
	        }
	    }
	    
	} // If no valid combination was found 
	
} 
		
		


	
	

	
	


