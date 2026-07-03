package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.IllegalMovementException;
import exception.InvalidMarbleException;

public class Four extends Standard {

	public Four(String name, String description,  Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 4, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1); // Requires exactly 1 marble
	}
	/*
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1 && marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()));
	}*/
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    if (!validateMarbleSize(marbles)) {
	        throw new InvalidMarbleException("Four card requires exactly 1 marble.");
	    }

	    try {
	        Marble marble = marbles.get(0);
	        boardManager.moveBy(marble, -4, false); // Move backward exactly 4 steps
	    } catch (IllegalMovementException e) {
	        throw new IllegalMovementException("Cannot move the marble.");
	    }
	}


}