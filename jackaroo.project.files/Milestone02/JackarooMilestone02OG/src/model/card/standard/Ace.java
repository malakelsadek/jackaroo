package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.CannotFieldException;
import exception.IllegalMovementException;
import exception.InvalidMarbleException;

public class Ace extends Standard {

	public Ace(String name, String description,  Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 1, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	
	
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return ( marbles.size()== 0 || marbles.size() == 1); // Requires exactly 1 marble
	} 	
	/*
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1 && marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()));
	}*/

	// Ace
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {

	    if (marbles == null || marbles.isEmpty()) {
	        try {
	            getGameManager().fieldMarble();
	        } catch (CannotFieldException e) {
	            throw new CannotFieldException("Cannot field the marble");
	        }
	    } else { 
	    	//Marble marble = marbles.get(0);
		    //boardManager.moveBy(marble, 1, false);
		    
	        try {
	            getBoardManager().moveBy(marbles.get(0), 1, false);
	        } catch (IllegalMovementException e) {
	            throw new IllegalMovementException("Cannot move the marble.");
	        }
	    }
	}



}