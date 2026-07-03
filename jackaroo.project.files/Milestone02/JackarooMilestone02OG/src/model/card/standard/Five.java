package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.IllegalMovementException;
import exception.InvalidMarbleException;

public class Five extends Standard {

	public Five(String name, String description, Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 5, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	/*
	@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1); // Requires exactly 1 marble
	}*/
	
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1);
	}
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    //if (marbles == null || marbles.size() != 1 || marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()))
	    //    throw new InvalidMarbleException("Five card must be used on an opponent's marble.");
     try{
	    Marble marble = marbles.get(0);
	    boardManager.moveBy(marble, 5, false); // Moves opponent's marble forward 5 steps
	}catch (IllegalMovementException e) {
        throw new IllegalMovementException("Cannot move the marble.");
    }
	} 

}