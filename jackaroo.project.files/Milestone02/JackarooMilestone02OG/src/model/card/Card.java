package model.card;

import java.util.ArrayList;
import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.InvalidMarbleException;

public abstract class Card {

	private final String name;
	private final String description;
	protected BoardManager boardManager;
	protected GameManager gameManager;

	public BoardManager getBoardManager() {
		return boardManager;
	}

	public void setBoardManager(BoardManager boardManager) {
		this.boardManager = boardManager;
	}

	public GameManager getGameManager() {
		return gameManager;
	}

	public void setGameManager(GameManager gameManager) {
		this.gameManager = gameManager;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public Card(String name, String description, BoardManager boardManager,
			GameManager gameManager) {
		this.name = name;
		this.description = description;
		this.boardManager = boardManager;
		this.gameManager = gameManager;
	}
	
	// methods
	
	/*
     * Checks whether the given marbles match the required number for the type of card.
     * This method should be overridden in subclasses.
     */
    public boolean validateMarbleSize(ArrayList<Marble> marbles) {
    	return (marbles != null && marbles.size() == 1);
    }
    
    public boolean validateMarbleColours(ArrayList<Marble> marbles) {
    	return (marbles != null && marbles.size() == 1 && marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()));
    }
    
    public abstract void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException;

}
