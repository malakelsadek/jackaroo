package model.card.standard;

import java.util.ArrayList;

import model.player.Marble;
import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.CannotFieldException;
import exception.IllegalMovementException;
import exception.InvalidMarbleException;

public class King extends Standard {

	public King(String name, String description,  Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, 13, suit, boardManager, gameManager);
		// TODO Auto-generated constructor stub
	}
	@Override
	public boolean validateMarbleSize(ArrayList<Marble> marbles) {
	    return (marbles.size() == 0 || marbles.size() == 1); 
	}
	/*
	@Override
	public boolean validateMarbleColours(ArrayList<Marble> marbles) {
	    return (marbles != null && marbles.size() == 1);
	}*/
	/*@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
		if(!validateMarbleSize(marbles)){
			throw new InvalidMarbleException("King card requires 1 or 0 marble");
		}
		
		 if (marbles == null || marbles.isEmpty()){
			 try{
			 getGameManager().fieldMarble();
			 }
			 catch(CannotFieldException e){
				 throw new CannotFieldException("Cannot field the marble");
			 }
		 }
		else{
			try{
	    Marble marble = marbles.get(0);
	    boardManager.moveBy(marble, 13, true); // Destroys all marbles in path
			}
			catch(IllegalMovementException e){
				throw new IllegalMovementException("King card can not move");
			}
		 }
	}*/
	
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    if (!validateMarbleSize(marbles)) {
	        throw new InvalidMarbleException("King card requires 1 or 0 marble");
	    }

	    if (marbles == null || marbles.isEmpty()) {
	        try {
	            // Field a marble if no marbles are selected
	            getGameManager().fieldMarble();
	        } catch (CannotFieldException e) {
	            throw new CannotFieldException("Cannot field the marble");
	        }
	    } else {
	        try {
	            Marble marble = marbles.get(0);
	            // Move the marble 13 steps forward, bypassing all blocking rules
	            System.out.println("Attempting to move marble: " + marble + " to position 13.");
	            boardManager.moveBy(marble, 13, true); // Destroys all marbles in path, bypassing blocking rules
	        } catch (IllegalMovementException e) {
	            System.out.println("Failed to move marble due to: " + e.getMessage());
	            throw new IllegalMovementException("King card cannot move");
	        }
	    }
	}



}