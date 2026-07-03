package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.CannotDiscardException;
import exception.InvalidMarbleException;

public class Ten extends Standard {

	public Ten(String name, String description,  Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 10, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	
	/*@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1); // Requires exactly 1 marble
	}*/
	
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
		return marbles.isEmpty() || marbles==null || marbles.size() == 1;
	}
	
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    // If no marbles are selected, discard a card from the next player
	    if (marbles == null || marbles.isEmpty()) {
	        try {
	            gameManager.discardCard(gameManager.getNextPlayerColour());
	        } catch (IndexOutOfBoundsException e) {
	            throw new CannotDiscardException("Next player has no cards to discard.");
	        }
	        return;
	    }

	    // Ensure exactly one marble is selected
	    if (marbles.size() != 1) {
	        throw new InvalidMarbleException("Ten card requires exactly 1 marble for movement.");
	    }

	    // Attempt to move the marble forward by 10 steps
	    Marble marble = marbles.get(0);
	    boardManager.moveBy(marble, 10, false);
	}


}