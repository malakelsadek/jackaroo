package model.card.wild;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.InvalidMarbleException;

public class Saver extends Wild {

	public Saver(String name, String description, BoardManager boardManager, GameManager gameManager) {
		super(name, description, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	
	
    
	
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1 && marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()));
	}
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    if (marbles == null || marbles.size() != 1 || marbles.get(0).getColour() != gameManager.getActivePlayerColour()) 
	        throw new InvalidMarbleException("Saver card must be used on the player's own marble.");

	    boardManager.sendToSafe(marbles.get(0)); // Moves marble to Safe Zone
	}



}
