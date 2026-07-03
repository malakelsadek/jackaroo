package model.card.standard;

import java.util.ArrayList;

import engine.GameManager;
import engine.board.BoardManager;
import exception.ActionException;
import exception.InvalidMarbleException;
import model.card.Card;
import model.player.Marble;

public class Standard extends Card {

	private final int rank;
	private final Suit suit;

	public Standard(String name, String description, int rank, Suit suit, BoardManager boardManager,
			GameManager gameManager) {
		super(name, description, boardManager, gameManager);
		this.suit = suit;
		this.rank = rank;
	}

	public int getRank() {
		return rank;
	}

	public Suit getSuit() {
		return suit;
	}
	
	@Override
	public void act(ArrayList<Marble> marbles) throws ActionException, InvalidMarbleException {
	    if ( marbles == null || marbles.size() != 1 ) throw new InvalidMarbleException("Standard card requires exactly 1 marble.");

	    Marble marble = marbles.get(0);
	    boardManager.moveBy(marble, this.getRank(), false); // Move forward by the card's value
	}

	
}