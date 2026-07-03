package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.InvalidMarbleException;

public class Queen extends Standard {

	public Queen(String name, String description,  Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 12, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1); // Requires exactly 1 marble
	}
	
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    // Ensure exactly 1 marble is selected
	    if (!validateMarbleSize(marbles)) {
	        throw new InvalidMarbleException("Queen card requires exactly 1 marble for movement.");
	    }

	    // If no marbles are provided, discard an opponent's card
	    if (marbles == null || marbles.isEmpty()) {
	        gameManager.discardCard();
	        return;
	    }

	    // Otherwise, move the selected marble forward by 12 steps
	    Marble marble = marbles.get(0);
	    boardManager.moveBy(marble, 12, false);
	}

}