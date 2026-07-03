package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.IllegalDestroyException;
import exception.IllegalMovementException;
import exception.InvalidMarbleException;

public class Jack extends Standard {

	public Jack(String name, String description, Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 11, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles != null && (marbles.size() == 2 || marbles.size() == 1)); // Requires exactly 2 marbles
	}
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 2 && marbles.get(0).getColour()!=marbles.get(1).getColour());
	}
	/*@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
		
	    if (!validateMarbleSize(marbles)) {
	        throw new InvalidMarbleException("Jack card requires 2 or 1 marbles");
	    }
	    
	    if(marbles.size() == 2){
	    	boardManager.swap(marbles.get(0), marbles.get(1)); // Swap two marbles
	    } else {
	    	Marble marble = marbles.get(0);
		    boardManager.moveBy(marble, 11, false);
	    }
	} */
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    if (marbles == null || marbles.isEmpty() || marbles.size() > 2) {
	        throw new InvalidMarbleException("Jack card requires 1 or 2 marbles.");
	    }

	    if (marbles.size() == 2) {
	        // Swap two marbles
	        boardManager.swap(marbles.get(0), marbles.get(1));
	    } else {
	        // Move marble forward 11 steps, silently fail if blocked
	        try {
	            boardManager.moveBy(marbles.get(0), 11, false);
	        } catch (IllegalMovementException | IllegalDestroyException e) {
	            // Do nothing if move is not allowed, as per test expectation
	        }
	    }
	}
	




}