package model.card.wild;

import java.util.ArrayList;

import engine.GameManager;
import engine.board.BoardManager;
import model.card.Card;
import model.player.Marble;

public abstract class Wild extends Card {

	public Wild(String name, String description, BoardManager boardManager, GameManager gameManager) {
		super(name, description, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}

	/*@Override
    public boolean validateMarbleSize(ArrayList<Marble> marbles) {
    	return (marbles != null && marbles.size() == 1);
    }*/
    
	/*@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null);
	}*/

	

}
