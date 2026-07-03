package engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import engine.board.Board;
import engine.board.SafeZone;
import exception.CannotDiscardException;
import exception.CannotFieldException;
import exception.GameException;
import exception.IllegalDestroyException;
import exception.InvalidCardException;
import exception.InvalidMarbleException;
import exception.SplitOutOfRangeException;
import model.Colour;
import model.card.Card;
import model.card.Deck;
import model.player.CPU;
import model.player.Marble;
import model.player.Player;

public class Game implements GameManager {

	private final Board board;
	private final ArrayList<Player> players;
	private final ArrayList<Card> firePit;
	private int currentPlayerIndex;
	private int turn;

	public Board getBoard() {
		return board;
	}

	public ArrayList<Player> getPlayers() {
		return players;
	}

	public ArrayList<Card> getFirePit() {
		return firePit;
	}

	public Game(String playerName) throws IOException {

		ArrayList<Colour> colours = new ArrayList<Colour>();

		int count = 0;
		while (count < 4) {
			int i = (int) (Math.random() * 4);
			Colour c = Colour.values()[i];
			if (!colours.contains(c)) {
				colours.add(c);
				count++;
			}
		}
		board = new Board(colours, this);
		Deck.loadCardPool(board, this);
		Player human = new Player(playerName, colours.get(0));
		human.setHand(Deck.drawCards());
		CPU cpu1 = new CPU("CPU 1", colours.get(1), board);
		cpu1.setHand(Deck.drawCards());
		CPU cpu2 = new CPU("CPU 2", colours.get(2), board);
		cpu2.setHand(Deck.drawCards());
		CPU cpu3 = new CPU("CPU 3", colours.get(3), board);
		cpu3.setHand(Deck.drawCards());

		players = new ArrayList<Player>();

		players.add(human);
		players.add(cpu1);
		players.add(cpu2);
		players.add(cpu3);

		firePit = new ArrayList<Card>();
		currentPlayerIndex = 0;
		turn = 0;

	}
	
	public void selectCard(Card card) throws InvalidCardException{
		Player currentPlayer = players.get(currentPlayerIndex);
		currentPlayer.selectCard(card);
	}
	
	public void selectMarble(Marble marble) throws InvalidMarbleException{
		 Player currentPlayer = players.get(currentPlayerIndex);
		 currentPlayer.selectMarble(marble);
	}
	
	public void deselectAll() {
	    Player currentPlayer = players.get(currentPlayerIndex);
	    currentPlayer.deselectAll();
	}

	
	public void editSplitDistance( int splitDistance) throws SplitOutOfRangeException {
		if ( splitDistance < 1 || splitDistance > 6 )
			throw new SplitOutOfRangeException();
			getBoard().setSplitDistance(splitDistance);
	}
	
	public boolean canPlayTurn() {
		Player currentPlayer = players.get(currentPlayerIndex);
		return currentPlayer.getHand().size() == turn;
	}
	
	/*public void playPlayerTurn() throws GameException {
	    // Allow the current player to play their turn
	    Player currentPlayer = players.get(currentPlayerIndex);
	    currentPlayer.play(); // Needs the player turn method in player which done by Nourhan.
	}*/

	/*public void playPlayerTurn() throws GameException {
	    players.get(currentPlayerIndex).play();
	    }
	    /*
	    Player currentPlayer = players.get(currentPlayerIndex);
		if(currentPlayer==null)throw new InvalidCardException("no player");
		currentPlayer.play();*/ 
	
	/* public void playPlayerTurn() {

	    // Check if the players list is properly initialized
	    if (players == null) {
	        System.out.println("Error: Players list is null.");
	        return;  // Exit the method gracefully if the players list is null
	    }

	    // Check if currentPlayerIndex is within bounds
	    if (currentPlayerIndex < 0 || currentPlayerIndex >= players.size()) {
	        System.out.println("Error: Invalid currentPlayerIndex: " + currentPlayerIndex);
	        return;  // Exit the method gracefully if the index is invalid
	    }

	    Player currentPlayer = players.get(currentPlayerIndex);

	    // Check if currentPlayer is null
	    if (currentPlayer == null) {
	        System.out.println("Error: Current player is null.");
	        return;  // Exit the method gracefully if the player is null
	    }
	    try {
	        currentPlayer.play();
	    } catch (Exception e) {
	        return;  // Exit if an error occurs during play()
	    }
	} */
	
	/* public void playPlayerTurn() throws GameException {
		   
	    Player currentPlayer = players.get(currentPlayerIndex);
	    
	    System.out.println("currentPlayer: " + currentPlayer);
	    System.out.println("getSelectedCard: " + currentPlayer.getSelectedCard());
	    
		if(currentPlayer.getSelectedCard() == null) {
			throw new InvalidCardException("No selected card for the player.");
		}
		
		currentPlayer.play();
	} */
	
	public void playPlayerTurn() throws GameException {
	    // Validate players list
	    if (players == null || players.isEmpty()) {
	        throw new InvalidCardException("Player list is null or empty.");
	    }

	    // Validate index
	    if (currentPlayerIndex < 0 || currentPlayerIndex >= players.size()) {
	        throw new InvalidCardException("Invalid current player index.");
	    }

	    Player currentPlayer = players.get(currentPlayerIndex);
	    
	    if (currentPlayer == null) {
	        throw new InvalidCardException("Current player is null.");
	    }

	    System.out.println("currentPlayer: " + currentPlayer);
	    System.out.println("getSelectedCard: " + currentPlayer.getSelectedCard());

	    // Check if selected card is set
	    if (currentPlayer.getSelectedCard() == null) {
	        throw new InvalidCardException("No selected card for the player.");
	    }

	    try {
	        currentPlayer.play();
	    } catch (Exception e) {
	        e.printStackTrace(); // Print the full stack trace to identify what's going wrong
	        throw new InvalidCardException("Error during play(): " + e.getMessage());
	    }

	} 
	


	
	/* public void endPlayerTurn() {
	    Player currentPlayer = players.get(currentPlayerIndex);

	    // (a) Remove the selected card from hand and add to firePit
	    Card selectedCard = currentPlayer.getSelectedCard();
	    if (selectedCard != null) {
	        currentPlayer.getHand().remove(selectedCard);
	        firePit.add(selectedCard);
	    }

	    // Deselect all selections
	    currentPlayer.deselectAll(); // method in player which done by nourhan

	    // Move to the next player (easier to understand version)
	    currentPlayerIndex++;
	    if (currentPlayerIndex == players.size()) {
	        currentPlayerIndex = 0; // go back to the first player if at the end of the list
	    }

	    // Increment the turn counter
	    turn++;

	    // If 4 turns have passed, start a new round
	    if (turn >= 4) {
	        turn = 0; // reset counter

	        // Refill all hands
	        for (Player player : players) {
	            player.setHand(Deck.drawCards());
	        }

	        // Refill the deck from firepit if fewer than 4 cards
	        if (Deck.getPoolSize() < 4) {
	            Deck.refillPool(firePit);
	            firePit.clear();
	        }
	    }
	} */
	
	public void endPlayerTurn() {
	    Player currentPlayer = players.get(currentPlayerIndex);

	    // (a) Remove the selected card from hand and add to firePit
	    Card selectedCard = currentPlayer.getSelectedCard();
	    if (selectedCard != null) {
	        currentPlayer.getHand().remove(selectedCard);
	        firePit.add(selectedCard);
	    }

	    // Deselect all selections
	    currentPlayer.deselectAll();

	    // Increment the turn counter
	    turn++;

	    // If 4 turns have passed and current player is the last player, start a new round
	    if (turn >= 4 && currentPlayerIndex == players.size() - 1) {
	        turn = 0; // reset counter

	        // Refill all hands
	        for (Player player : players) {
	            ArrayList<Card> newHand = Deck.drawCards();
	            if (newHand.isEmpty()) {
	                throw new IllegalStateException("Deck is empty. Cannot refill player hands.");
	            }
	            player.setHand(newHand);
	        }

	        // Refill the deck from firepit if fewer than 4 cards
	        if (Deck.getPoolSize() < 4) {
	            if (!firePit.isEmpty()) {
	                Deck.refillPool(firePit);
	                firePit.clear();
	            } else {
	                throw new IllegalStateException("FirePit is empty. Cannot refill the deck.");
	            }
	        }
	    }

	    // Move to the next player
	    currentPlayerIndex++;
	    if (currentPlayerIndex == players.size()) {
	        currentPlayerIndex = 0;
	    }
	}
	
	public Colour checkWin() {
		ArrayList<SafeZone> safeZones = board.getSafeZones();
	    for (SafeZone sz : safeZones) {
	        if (sz.isFull()) {
	            return sz.getColour(); // Winner found
	        }
	    }
	    return null; // No winner yet
	}
	
	@Override
	public void sendHome(Marble marble) {
	    for (Player player : players) { // Find the owner of the marble
	        // Add the marble back to the player's Home Zone
	        if (player.getColour().equals(marble.getColour())) {
	            player.regainMarble(marble); // Uses the regainMarble method in Player
	            return;
	        }
	    }
	}
	
	@Override
	public void fieldMarble() throws CannotFieldException, IllegalDestroyException {
	    Player currentPlayer = players.get(currentPlayerIndex); // Get the current player

	    Marble marble = currentPlayer.getOneMarble(); // uses the oneMarble method in people

	    if (marble == null) { // If no marble is available, throw an exception
	        throw new CannotFieldException("No marble available to field.");
	    }

	    board.sendToBase(marble); // send the marble to the Base Cell
	    currentPlayer.getMarbles().remove(marble); // Remove the marble from the player's Home zone
	}

		
	@Override
	public void discardCard(Colour colour) throws CannotDiscardException {
		
	    for (Player player : players) { // Find the player with the given colour
	        if (player.getColour().equals(colour)) {
	            if (player.getHand().isEmpty() || player==null) { // Check if the player has cards in hand
	                throw new CannotDiscardException("Player has no cards");
	            }
	            Random random = new Random(); // Discard a random card from the player hand
	            int cardIndex = random.nextInt(player.getHand().size());
	            player.getHand().remove(cardIndex); // Remove the card at the random index
	            return;
	        }
	    }
	    // If no player with the given colour is found, throw an exception
	    throw new CannotDiscardException("the given colour not found");
	}

	@Override
	public void discardCard() throws CannotDiscardException {
	    // create a list of players excluding the current player
	    ArrayList<Player> otherPlayers = new ArrayList<>(players);
	    otherPlayers.remove(players.get(currentPlayerIndex));

	    // check if there are any other players
	    if (otherPlayers.isEmpty()) {
	        throw new CannotDiscardException("No other players available to discard a card.");
	    }

	    // select a random player from the remaining players
	    Random random = new Random();
	    Player randomPlayer = otherPlayers.get(random.nextInt(otherPlayers.size()));

	    // check if the selected player has any cards in hand
	    if (randomPlayer.getHand().isEmpty()) {
	        throw new CannotDiscardException("Selected player has no cards to discard.");
	    }

	    // discard a random card from the selected player hand
	    int cardIndex = random.nextInt(randomPlayer.getHand().size());
	    randomPlayer.getHand().remove(cardIndex);
	}

	@Override
	public Colour getActivePlayerColour() {
		Player currentPlayer = players.get(currentPlayerIndex);
		// get the current player using the currentPlayerIndex
		
		return currentPlayer.getColour();// return the colour of the current player
	}

	@Override
	public Colour getNextPlayerColour() {
		// calculate the next player index
		int nextPlayerIndex = currentPlayerIndex + 1;
		
		if (nextPlayerIndex >= players.size()) {
			nextPlayerIndex = 0; // set to zero if equal the size to get the first player
		}
	
		// get the next player
		Player nextPlayer = players.get(nextPlayerIndex);
	
		// return the colour of the next player
		return nextPlayer.getColour();
	}

	
}