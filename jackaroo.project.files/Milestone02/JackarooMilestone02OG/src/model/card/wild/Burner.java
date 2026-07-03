package model.card.wild;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.InvalidMarbleException;

public class Burner extends Wild {

	public Burner(String name, String description, BoardManager boardManager, GameManager gameManager) {
		super(name, description, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}

	
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1 && !marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()));
	}
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    if (marbles == null || marbles.size() != 1 || marbles.get(0).getColour().equals(gameManager.getActivePlayerColour())) 
	        throw new InvalidMarbleException("Burner card must be used on an opponent's marble.");

	    boardManager.destroyMarble(marbles.get(0)); // Removes opponent’s marble from board
	}


}
