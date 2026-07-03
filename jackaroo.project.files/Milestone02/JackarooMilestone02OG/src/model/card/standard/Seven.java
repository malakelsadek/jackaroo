package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.IllegalMovementException;
import exception.InvalidMarbleException;

public class Seven extends Standard {

	public Seven(String name, String description,  Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 7, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}

	/*@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 2); // Requires exactly 2 marbles
	}*/
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 2 && marbles.get(0).getColour().equals(gameManager.getActivePlayerColour()) 
	            && marbles.get(1).getColour().equals(gameManager.getActivePlayerColour()));
	}
	
	@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
		return marbles.size() == 2 || marbles.size()== 1 || marbles == null;
	}

	/* @Override
	public void act(ArrayList<Marble> marbles) throws ActionException,InvalidMarbleException {
		int splitDistance = getBoardManager().getSplitDistance();
		
		if(marbles.size() == 2) {
			try{
				if(splitDistance > 6 || splitDistance <= 0) {
					throw new SplitOutOfRangeException("Splitting distance is not correct.");
				}
			
				getBoardManager().moveBy(marbles.get(0), splitDistance, false);
				getBoardManager().moveBy(marbles.get(1), 7-splitDistance, false);
			
			} catch(SplitOutOfRangeException e) {
				throw new InvalidMarbleException("Failed move marbles according to the split distance rule");
			}
		} else {
			try{
			     getBoardManager().moveBy(marbles.get(0), 7, false);
			}
			 catch(IllegalMovementException e) {
				 throw new IllegalMovementException("Can not move the marble forward");
			}
		}
	} */
	
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    BoardManager board = getBoardManager();

	    if (marbles == null || marbles.isEmpty()) {
	        throw new InvalidMarbleException("No marbles provided.");
	    }

	    if (marbles.size() == 2) {
	        int splitDistance = board.getSplitDistance();

	        if (splitDistance <= 0 || splitDistance >= 7) {
	            throw new InvalidMarbleException("Splitting distance must be between 1 and 6.");
	        }

	        try {
	            board.moveBy(marbles.get(0), splitDistance, false);
	            board.moveBy(marbles.get(1), 7 - splitDistance, false);
	        } catch (IllegalMovementException e) {
	            throw new InvalidMarbleException("Split move failed: " + e.getMessage());
	        }
	    } else if (marbles.size() == 1) {
	        try {
	            board.moveBy(marbles.get(0), 7, false);
	        } catch (IllegalMovementException e) {
	            throw new InvalidMarbleException("Cannot move the marble forward 7 steps.");
	        }
	    } else {
	        throw new InvalidMarbleException("Seven card requires 1 or 2 marbles.");
	    }
	}

	
	
	
	

}