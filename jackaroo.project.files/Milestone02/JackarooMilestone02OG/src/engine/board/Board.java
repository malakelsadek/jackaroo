package engine.board;

import java.util.ArrayList;

import engine.GameManager;
import exception.CannotFieldException;
import exception.IllegalDestroyException;
import exception.IllegalMovementException;
import exception.IllegalSwapException;
import exception.InvalidMarbleException;
import model.Colour;
import engine.board.Cell;
import engine.board.SafeZone;
import model.player.Marble;
import model.player.Player;

public class Board implements BoardManager {

	private final GameManager gameManager;
	private final ArrayList<Cell> track;
	private final ArrayList<SafeZone> safeZones;
	private int splitDistance;

	public int getSplitDistance() {
		return splitDistance;
	}

	public void setSplitDistance(int splitDistance) {
		this.splitDistance = splitDistance;
	}

	public GameManager getGameManager() {
		return gameManager;
	}

	public ArrayList<Cell> getTrack() {
		return track;
	}

	public ArrayList<SafeZone> getSafeZones() {
		return safeZones;
	}

	public Board(ArrayList<Colour> colourOrder, GameManager gameManager) {
		this.gameManager = gameManager;
		track = new ArrayList<Cell>();
		safeZones = new ArrayList<SafeZone>();
		splitDistance = 3;

		for (int i = 0; i < 100; i++) {
			if (i == 0 || i == 25 || i == 50 || i == 75)
				track.add(new Cell(CellType.BASE));
			else if (i == 98 || i == 23 || i == 48 || i == 73)
				track.add(new Cell(CellType.ENTRY));
			else
				track.add(new Cell(CellType.NORMAL));
		}

		for (int i = 0; i < 8; i++) {
			assignTrapCell();
		}

		for (int i = 0; i < colourOrder.size(); i++) {
			SafeZone s = new SafeZone(colourOrder.get(i));
			safeZones.add(s);
		}

	}

	private void assignTrapCell() {

		boolean found = false;

		while (!found) {
			int i = (int) (Math.random() * 100);
			if (track.get(i).getCellType().equals(CellType.NORMAL)
					&& !track.get(i).isTrap()) {
				track.get(i).setTrap(true);
				found = true;
			}
		}

	}
	
	
	
	// milestone02 methods
	private ArrayList<Cell> getSafeZone(Colour colour){
		 for (SafeZone sz : safeZones) { // for each safezone in the safezone arraylist
			 if (sz.getColour().equals(colour)) { // check if the colour of the safezone is the same as the colour target input
				 return sz.getCells(); // return the cells using previously created method
			 }
		 }
		 return null; // default value if none is found
	}
	
	private int getPositionInPath(ArrayList<Cell> path, Marble marble) {	
		int index = -1;	// marble is not found at first
		
		for (int i = 0; i < path.size(); i++) { // loop through each cell in the path array list
			Cell cell = path.get(i); // get the index of the cell
			
			if (cell.getMarble() != null && cell.getMarble().equals(marble)) { // check if that index isnt null, and equals the marble
				index = i; // update the index and break
				break;
			}
		}
		return index; // return the final index; -1 if not found & i if index is found
	}	
	
	private int getBasePosition(Colour colour) {
		int basePosition = -1; // base is not found at first
		if(colour==null) return -1;
		switch (colour) { // based on the color return the base position
		case RED: 
			basePosition = 0; // positions taken from project description document
			break;
		case BLUE: 
			basePosition = 25;
			break;
		case YELLOW:
			basePosition =50;
			break;
		case GREEN:
			basePosition = 75;
			break;
		default: 
			basePosition = -1;
		}
		
		return basePosition; // return the final base position
	}	
	
	private int getEntryPosition(Colour colour) {
		 int entryPosition = -1; // defaulted to not found at first
		 if(colour==null) return -1;
		 switch (colour) { // based on the colour return the entry position
		 case RED:
			 entryPosition = 98; // positions taken from project description document
			 break;
		 case BLUE:
			 entryPosition = 23;
			 break;
		 case YELLOW:
			 entryPosition = 48;
			 break;
		 case GREEN:
			 entryPosition = 73;
			 break;
		 default: 
			 entryPosition = -1;
		 }
		 
		 return entryPosition;
	 }	
	
	
	
	
	
	
	
	
	/*private ArrayList<Cell> validateSteps(Marble marble, int steps) throws IllegalMovementException {
	    ArrayList<Cell> path = new ArrayList<>(); // creating a list for the full path 

	    // 1. find the marble's current position (check if the marble is on the track, safezone, or neither)
	    System.out.println("DEBUG: about to call currentMarblePosition()");
	    String currentPosition = currentMarblePosition(marble); // helper method to get marble position
	    System.out.println("DEBUG: currentPosition = " + currentPosition);

	    if (currentPosition.equals("Neither")) {
	        throw new IllegalMovementException("Marble is not on the track or in a Safe Zone.");
	    }

	    // 2. handling when the marble is on the track 
	    if (currentPosition.equals("onTrack")) {
	        System.out.println("DEBUG: Marble is on the track.");
	        int trackPosition = findIfOnTrack(marble); // helper method
	        System.out.println("DEBUG: trackPosition = " + trackPosition);
	        int maxStepsToTheEnd = 100 - trackPosition; // distance between last cell and current cell
	        int entryPos = getEntryPosition(marble.getColour()); // using previously created method
	        System.out.println("DEBUG: entryPos = " + entryPos);
	        int stepsToSafeZone = Math.abs(entryPos - trackPosition); // distance between entry position and current TRACK position
	        System.out.println("DEBUG: stepsToSafeZone = " + stepsToSafeZone);
	        int remaining = stepsToSafeZone - steps; // remaining steps to safezone
	        System.out.println("DEBUG: remaining steps = " + remaining);
	        int maxSafeZoneSteps = calculateSafeZoneEnd(0, marble); // Get max allowable steps in Safe Zone
	        Colour currentPlayerColour = gameManager.getActivePlayerColour(); // interface method
	        System.out.println("DEBUG: currentPlayerColour = " + currentPlayerColour);

	        if (steps > maxStepsToTheEnd) {
	            throw new IllegalMovementException("Steps go beyond the allowable steps available on the track.");
	        } else {
	            if (steps == stepsToSafeZone) { // when the marble goes from the track to the safezones
	                System.out.println("DEBUG: Moving from track to Safe Zone");
	                path.addAll(calcTrackPath(trackPosition, stepsToSafeZone));
	            } else if (steps > stepsToSafeZone) {
	                System.out.println("DEBUG: Moving on track and then to Safe Zone");
	                path.addAll(calcTrackPath(trackPosition, stepsToSafeZone));
	                if (remaining > maxSafeZoneSteps) {
	                    throw new IllegalMovementException("Steps exceed allowable Safe Zone distance.");
	                } else {
	                    path.addAll(calcSafeZonePath(0, remaining, marble)); // starts at position 0 in safe zone
	                }
	            } else {
	                System.out.println("DEBUG: Moving only on the track");
	                path.addAll(calcTrackPath(trackPosition, steps)); // marble just stays on the track
	            }
	        }

	        if (!marble.getColour().equals(currentPlayerColour) && steps >= stepsToSafeZone) {
	            throw new IllegalMovementException("Card 5: Opponent's marble cannot enter the Safe Zone.");
	        }
	    }

	    // 3. when the marble is in the safezone
	    if (currentPosition.equals("inSafeZone")) {
	    	
	        System.out.println("DEBUG: Marble is in the Safe Zone.");
	        int safeZonePosition = findIfInSafeZone(marble); // get current position
	        System.out.println("DEBUG: safeZonePosition = " + safeZonePosition);
	        int maxStepsToEnd = calculateSafeZoneEnd(safeZonePosition, marble); // helper method
	        System.out.println("DEBUG: maxStepsToEnd = " + maxStepsToEnd);

	        if (steps < 0) {
	            throw new IllegalMovementException("Card 4: Backward movement in Safe Zones is not allowed.");
	        }

	        if (steps > maxStepsToEnd) {
	            throw new IllegalMovementException("Steps exceed the allowable Safe Zone cells.");
	        }

	        path.addAll(calcSafeZonePath(safeZonePosition, steps, marble));
	    }

	    return path; // full path from the start to target destination
	}

	// ===== Helper Methods =====

	private String currentMarblePosition(Marble m) {
	    //System.out.println("DEBUG: about to call findIfOnTrack() and findIfInSafeZone()");

	    int trackPosition = findIfOnTrack(m);
	    int safeZonePosition = findIfInSafeZone(m);

	    //System.out.println("DEBUG: trackPosition = " + trackPosition + ", safeZonePosition = " + safeZonePosition);

	    if (trackPosition != -1) {
	        return "onTrack";
	    } else if (safeZonePosition != -1) {
	        return "inSafeZone";
	    } else {
	        return "Neither";
	    }
	}

	private int findIfOnTrack(Marble m) {
	    //System.out.println("DEBUG: about to search for marble in the track");
	    for (int i = 0; i < track.size(); i++) {
	        Cell cell = track.get(i);
	        if (cell.getMarble() != null && cell.getMarble().equals(m)) {
	            //System.out.println("DEBUG: Found marble at position " + i);
	            return i;
	        }
	    }
	    //System.out.println("DEBUG: Marble not found on the track.");
	    return -1;
	}

	private int findIfInSafeZone(Marble m) {
	    //System.out.println("DEBUG: about to search for marble in the Safe Zone");
	    ArrayList<Cell> safeZone = getSafeZone(m.getColour());
	    for (int i = 0; i < safeZone.size(); i++) {
	        Cell cell = safeZone.get(i);
	        if (cell.getMarble() != null && cell.getMarble().equals(m)) {
	            //System.out.println("DEBUG: Found marble at position " + i);
	            return i;
	        }
	    }
	    //System.out.println("DEBUG: Marble not found in the Safe Zone.");
	    return -1;
	}

	private ArrayList<Cell> calcTrackPath(int cp, int s) {
	    ArrayList<Cell> trackPath = new ArrayList<>();
	    int sizeOfTrack = track.size();
	    int CP = cp;

	    //System.out.println("DEBUG: Calculating track path from position " + cp + " for " + s + " steps.");

	    for (int i = 0; i < s; i++) {
	        trackPath.add(track.get(CP));
	        CP++;
	        if (CP > sizeOfTrack - 1) {
	            CP = 0; // circular wrap around
	        }
	    }

	    return trackPath;
	}

	private ArrayList<Cell> calcSafeZonePath(int ep, int s, Marble m) throws IllegalMovementException {
	    ArrayList<Cell> safeZonePath = new ArrayList<>();
	    ArrayList<Cell> safeZone = getSafeZone(m.getColour());

	    int currentSafeZonePosition = ep;
	    //System.out.println("DEBUG: Calculating Safe Zone path from entry position " + ep + " for " + s + " steps.");

	    for (int i = 0; i < s; i++) {
	        if (currentSafeZonePosition >= safeZone.size()) {
	            throw new IllegalMovementException("Steps exceed allowable Safe Zone distance.");
	        } else {
	            safeZonePath.add(safeZone.get(currentSafeZonePosition));
	            currentSafeZonePosition++;
	        }
	    }
	    return safeZonePath;
	}

	private int calculateSafeZoneEnd(int cszp, Marble m) {
	    ArrayList<Cell> safeZone = getSafeZone(m.getColour());
	    int maxSteps = (safeZone.size() - 1) - cszp;
	    //System.out.println("DEBUG: maxStepsToEnd in Safe Zone = " + maxSteps);
	    return maxSteps;
	}*/
	
	/* private ArrayList<Cell> validateSteps(Marble marble, int steps) throws IllegalMovementException {
	    ArrayList<Cell> path = new ArrayList<>();
	    String pos = currentMarblePosition(marble);

	    if (pos.equals("Neither")) throw new IllegalMovementException("Marble is not on the track or in a Safe Zone.");

	    Colour active = gameManager.getActivePlayerColour();
	    boolean isOpponent = !marble.getColour().equals(active);

	    if (pos.equals("onTrack")) {
	        int curr = findIfOnTrack(marble);
	        int entry = getEntryPosition(marble.getColour());
	        int toEntry = Math.abs(entry - curr);
	        int safeMax = calculateSafeZoneEnd(0, marble);

	        if (steps > 100) throw new IllegalMovementException("Steps go beyond track range.");
	        if (steps < toEntry) {
	            path.addAll(calcTrackPath(curr, steps));
	        } else {
	            path.addAll(calcTrackPath(curr, toEntry));
	            int remain = steps - toEntry;
	            if (remain > safeMax)
	                throw new IllegalMovementException("Steps exceed allowable Safe Zone cells.");
	            if (isOpponent)
	                throw new IllegalMovementException("Card 5: Opponent marble cannot enter Safe Zone.");
	            path.addAll(calcSafeZonePath(0, remain, marble));  
	        }
	    } 

	    if (pos.equals("inSafeZone")) {
	        if (steps < 0) throw new IllegalMovementException("Card 4: Cannot move backwards in Safe Zone.");
	        int start = findIfInSafeZone(marble);
	        int max = calculateSafeZoneEnd(start, marble);
	        if (steps > max) throw new IllegalMovementException("Steps exceed Safe Zone range.");
	        path.addAll(calcSafeZonePath(start, steps, marble));
	    }

	    return path;
	} */

	/*private ArrayList<Cell> validateSteps(Marble marble, int steps) throws IllegalMovementException {
		
		
		
		
		ArrayList<Cell> path = new ArrayList<>(); // creating a list for the full path 
		
		// 1. find the marble's current position (check if the marble is on the track, safezone, or niether)
		
			
			 String currentPosition = currentMarblePosition(marble); // helper method to get marble position
			 
			 if (currentPosition.equals("Neither")) {
				 throw new IllegalMovementException("Marble is not on the track or in a Safe Zone.");
			 }
		 
			 
		// 2. handling when the marble is on the track 
			 
			 if (currentPosition.equals("onTrack")) {
				 int trackPosition = findIfOnTrack(marble); // helper method
				 int maxStepsToTheEnd = 100 - trackPosition; // distance between last cell and current cell
				 int entryPos = getEntryPosition(marble.getColour()); // using previously created method
				 int stepsToSafeZone = Math.abs(entryPos - trackPosition); // distance between entry position and current TRACK position
				 int remaining = steps - stepsToSafeZone; // remaining steps to safezone
				 int maxSafeZoneSteps = calculateSafeZoneEnd(0, marble);   // Get max allowable steps in Safe Zone
				 Colour currentPlayerColour = gameManager.getActivePlayerColour(); // interface method
				 
				 if (steps > maxStepsToTheEnd) { // check if steps is validated
					 throw new IllegalMovementException("Steps go beyond the allowable steps available on the track.");
				 } else {
					 if (steps == stepsToSafeZone) { // when the marble goes from the track to the safezones & adding to the path
						 path.addAll(calcTrackPath(trackPosition, stepsToSafeZone)); // move directly to track
					 } else if (steps > stepsToSafeZone) {
						 path.addAll(calcTrackPath(trackPosition, stepsToSafeZone)); // moves on track and the safezones
						 if (remaining > maxSafeZoneSteps) {
							 throw new IllegalMovementException("Steps exceed allowable Safe Zone distance."); // cannot move to cells that dont exist
						 } else {
							 path.addAll(calcSafeZonePath(entryPos, remaining, marble));
						 }
					 } else {
						 path.addAll(calcTrackPath(trackPosition, steps)); // marble just stays on the track
					 }
				 }
				 if (!marble.getColour().equals(currentPlayerColour) || steps > stepsToSafeZone) {
					    throw new IllegalMovementException("Card 5: Opponent's marble cannot enter the Safe Zone.");
				 }
			 }
		 
			 
		 // 3. when the marble is in the safezone
			 
			 if (currentPosition.equals("inSafeZone")) {
				 int safeZonePosition = findIfInSafeZone(marble); // get current position
				 int maxStepsToEnd = calculateSafeZoneEnd(safeZonePosition, marble); // helper method
				 		 
				 if (steps < 0) { // check the backwards movement
					 throw new IllegalMovementException("Card 4: Backward movement in Safe Zones is not allowed.");
				 }
				 
				 if (steps > maxStepsToEnd) { // check if the steps exceed the safe zones
					 throw new IllegalMovementException("Steps exceed the allowable Safe Zone cells.");
				 }
				 
				 path.addAll(calcSafeZonePath(safeZonePosition, steps, marble)); // adding the safezone path to the full path			 
				 
			 }
			 
		 // 4. handling card 4 and 5
			 // card 4 prevented backward movement in the inSafeZone
			 // card 5: making sure the marble if its an opponent's cannot enter the safezone	
			 
			 
			 
		 //	5. return the full path 
			 
			 return path; // full path from the start to target destination
	}*/	 
	
	/*private ArrayList<Cell> validateSteps(Marble marble, int steps) throws IllegalMovementException {
		
		System.out.println("Marble colour:  " + marble.getColour());
		System.out.println("Steps: " + steps);
		
		
	    ArrayList<Cell> path = new ArrayList<>();
	    
	    // Identify the current position of the marble (either on track or in Safe Zone)
	    String position = currentMarblePosition(marble);
	    Colour activeColour = gameManager.getActivePlayerColour();
	    boolean isOpponent = !marble.getColour().equals(activeColour);
	    
	    System.out.println("Debug: Initial path size: " + path.size());
	    
	    // Check if the marble is on track or in the Safe Zone
	    if (position.equals("Neither")) {
	        throw new IllegalMovementException("Marble is not on the track or in a Safe Zone.");
	    }
	    
	    if (position.equals("onTrack")) {
	        // Handle case when marble is on track
	        int currentPosition = findIfOnTrack(marble);
	        int entryPosition = getEntryPosition(marble.getColour());
	        int distanceToEntry = Math.abs(entryPosition - currentPosition);  // Distance to Safe Zone entry
	        int safeZoneMaxSteps = calculateSafeZoneEnd(0, marble);  // Max steps within the Safe Zone

	        // Check if the number of steps exceeds the available space on the track
	        if (steps > 100) {
	            throw new IllegalMovementException("Steps exceed track range.");
	        }

	        // If marble can only move on the track (not yet in Safe Zone)
	        if (steps <= distanceToEntry) {
	            path.addAll(calcTrackPath(currentPosition, steps));  // Add path on the track
	            System.out.println("Debug: Path size after adding track path: " + path.size());
	        } else {
	            // If moving into Safe Zone, first cover the track to the entry point
	            path.addAll(calcTrackPath(currentPosition, distanceToEntry));
	            System.out.println("Debug: Path size after adding track path to entry: " + path.size());
	            int remainingSteps = steps - distanceToEntry;

	            // Ensure remaining steps fit within the Safe Zone
	            if (remainingSteps > safeZoneMaxSteps) {
	                throw new IllegalMovementException("Steps exceed allowable Safe Zone cells.");
	            }

	            // Add path in the Safe Zone
	            path.addAll(calcSafeZonePath(0, remainingSteps, marble));
	            System.out.println("Debug: Path size after adding Safe Zone path: " + path.size());
	        }
	    } else if (position.equals("inSafeZone")) {
	        // Handle case when marble is in Safe Zone
	        int startPosition = findIfInSafeZone(marble);
	        int safeZoneEnd = calculateSafeZoneEnd(startPosition, marble);

	        // If the steps exceed the Safe Zone, throw an exception
	        if (steps > safeZoneEnd) {
	            throw new IllegalMovementException("Steps exceed Safe Zone range.");
	        }

	        // Add path within the Safe Zone
	        path.addAll(calcSafeZonePath(startPosition, steps, marble));
	        System.out.println("Debug: Path size after adding Safe Zone path from Safe Zone: " + path.size());
	    }

	    // Handle special case for opponent marbles
	    if (isOpponent && position.equals("onTrack")) {
	        int currentPosition = findIfOnTrack(marble);
	        int entryPosition = getEntryPosition(marble.getColour());
	        int distanceToEntry = Math.abs(entryPosition - currentPosition);

	        // Opponent's marble should not enter the Safe Zone
	        if (steps >= distanceToEntry) {
	            throw new IllegalMovementException("Opponent marble cannot enter Safe Zone.");
	        }
	    }

	    return path;
	} */
		
	/*private ArrayList<Cell> validateSteps(Marble marble, int steps) throws IllegalMovementException {
	    ArrayList<Cell> path = new ArrayList<>();
	    Colour activeColour = gameManager.getActivePlayerColour();
	    boolean isOpponent = !marble.getColour().equals(activeColour);
	    
	    String position = currentMarblePosition(marble);
	    if (position.equals("Neither")) {
	        throw new IllegalMovementException("Marble is not on the track or in a Safe Zone.");
	    }

	    Cell startCell = null;
	    Cell endCell = null;

	    if (position.equals("onTrack")) {
	        int currentPosition = findIfOnTrack(marble);
	        int entryPosition = getEntryPosition(marble.getColour());
	        int distanceToEntry = Math.abs(entryPosition - currentPosition);
	        int safeZoneMaxSteps = calculateSafeZoneEnd(0, marble);

	        System.out.println("current pos: " + currentPosition);
	        System.out.println("entry pos: " + entryPosition);
	        System.out.println("distance to entry: " + distanceToEntry);
	        System.out.println("safe zone max steps: " + safeZoneMaxSteps);
	        
	        startCell = track.get(currentPosition);

	        if (isOpponent && steps >= distanceToEntry) {
	            throw new IllegalMovementException("Opponent marble cannot enter Safe Zone.");
	        }

	        if (steps <= distanceToEntry) {
	            // Move entirely on the track
	            int endIndex = (currentPosition + steps) % track.size(); // for circular cells 
	            endCell = track.get(endIndex);
	        } else {
	            // Move into Safe Zone
	            int stepsOnTrack = distanceToEntry;
	            int remainingSteps = steps - stepsOnTrack;
	            
	            System.out.println("steps on track: " + stepsOnTrack);
		        System.out.println("remaining steps: " + remainingSteps);

	            if (remainingSteps > safeZoneMaxSteps + 1) {
	                throw new IllegalMovementException("Steps exceed allowable Safe Zone cells.");
	            }

	            ArrayList<Cell> safeZone = getSafeZone(marble.getColour());
	            endCell = safeZone.get(remainingSteps - 1);
	        }
	    } else if (position.equals("inSafeZone")) {
	        int safeZonePos = findIfInSafeZone(marble);
	        int safeZoneEnd = calculateSafeZoneEnd(safeZonePos, marble);
	        ArrayList<Cell> safeZone = getSafeZone(marble.getColour());

	        if (steps > safeZoneEnd) {
	            throw new IllegalMovementException("Steps exceed Safe Zone range.");
	        }

	        startCell = safeZone.get(safeZonePos);
	        endCell = safeZone.get(safeZonePos + steps);
	    }

	    // Add only start and end Cell
	    path.add(startCell);
	    path.add(endCell);

	    return path;
	}*/
	
	private ArrayList<Cell> validateSteps(Marble marble, int steps) throws IllegalMovementException {	
	    ArrayList<Cell> path = new ArrayList<>(); // returns an arraylist of cells

	    // PART 1: Identify the currentPosition of the marble
	    String position = currentMarblePosition(marble);

	    // PART 2: If the marble is neither on the track nor in the Safe Zone
	    if (position.equals("Neither")) {
	        throw new IllegalMovementException("Marble is not on the track or in a Safe Zone, cannot be moved.");
	    }
	    
	    Colour activeColour = gameManager.getActivePlayerColour();
	    boolean isOpponent = !marble.getColour().equals(activeColour);
	    
	    

	    // PART 3: If the marble is one track
	    if (position.equals("onTrack")) {
	        int currentPosition = findIfOnTrack(marble);
	        int entryPosition = getEntryPosition(marble.getColour());
	        int distanceToEntry = Math.abs(entryPosition - currentPosition);
	        int safeZoneMaxSteps = calculateSafeZoneEnd(0, marble);
	        
	        // i. If the number of steps is more than the distance the marble could move to reach the end
	        if (steps > track.size()) {
	            throw new IllegalMovementException("Steps exceed track range.");
	        }
	        
	        // ii. if the number of steps is more than distance left to my Safe Zone Entry
	        if (steps <= distanceToEntry) {
	            path.addAll(calcTrackPath(currentPosition, steps)); // current to target
	        } else {
	        	if (!isOpponent) {
	        		path.addAll(calcTrackPath(currentPosition, distanceToEntry)); // current to target
	        		
	        		int remainingSteps = steps - distanceToEntry;
	        		
	        		if (remainingSteps > safeZoneMaxSteps + 1) {
		                throw new IllegalMovementException("Steps exceed allowable Safe Zone cells.");
		            }
		            path.addAll(calcSafeZonePath(0, remainingSteps, marble)); // steps in safezone
	        		
	        	} else {
	        		path.addAll(calcTrackPath(currentPosition, steps)); // current to target
	        	}
	        }
	        
	        
	    // PART 4: if the marble is within the player’s Safe Zone  
	    } else if (position.equals("inSafeZone")) {
	        int startPosition = findIfInSafeZone(marble);
	        int safeZoneEnd = calculateSafeZoneEnd(startPosition, marble);

	        // i. if a marble is moving backwards in Safe Zone, throw an IllegalMovementException indicating the reason
	        if (steps < 0) { // CARD FOUR
	        	throw new IllegalMovementException("Can't move backwards in Safe Zone.");
	        }
	        // ii. f the number of steps is more than the distance the marble could move to reach the end, throw an IllegalMovementException indicating that the rank of the card played is too high
	        if (steps > safeZoneEnd) {
	            throw new IllegalMovementException("Steps exceed Safe Zone range.");
	        }
	        
	        // iii. therwise, the Safe Zone part a marble will move from current position to target
	        path.addAll(calcSafeZonePath(startPosition, steps, marble));
	    }
	
	    // PART 5: Return the full path
	    return path;
	} 
	// helper methods for validateSteps
	private String currentMarblePosition(Marble m) {		
		 // find positions for track and safe zone
		 int trackPosition = findIfOnTrack(m); 
		 int safeZonePosition = findIfInSafeZone(m);			 
		 
		 // check if the position is track, safezone, or neither (and throw exception)
		 if (trackPosition != -1) {
			 return "onTrack";
		 } else if (safeZonePosition != -1) {
			 return "inSafeZone";
		 } else {
			 return "Neither";
		 }
	 }
	private int findIfOnTrack(Marble m) {
		 for (int i = 0; i < track.size(); i++) { // looping through each cell in the track list
			 Cell cell = track.get(i); // getting the index of the cell in the track list
			 if (cell.getMarble() != null && cell.getMarble().equals(m)) { // checking if that cell is not empty and that it is the marble in the input
				 return i; // marble was found on the track in this position
			 }
		 }
		 return -1; // marble wasn't found on the track
	 }
	private int findIfInSafeZone(Marble m) {
    	 ArrayList<Cell> safeZone = getSafeZone(m.getColour()); // get an array of safezones based on the colour of the marble m
    	    for (int i = 0; i < safeZone.size(); i++) { // looping through the created list above
    	        Cell cell = safeZone.get(i); // getting the index of the cell
    	        if (cell.getMarble() != null && cell.getMarble().equals(m)) { // checking if the cell is the marble and isn't null
    	        	return i; // marble was found in safezones in this position
    	        }
    	    }
    	    return -1; // marble wasn't found in the safezones
	 }
	private ArrayList<Cell> calcTrackPath(int cp, int s) {	  	    
	    ArrayList<Cell> trackPath = new ArrayList<>();
	    int sizeOfTrack = track.size();
	    int CP = cp;

	    if (s > 0) {
	        for (int i = 0; i <= s; i++) {	
	            trackPath.add(track.get(CP));
	            CP = (CP + 1) % sizeOfTrack;
	        }
	    } else {
	        for (int i = 0; i <= Math.abs(s); i++) {	            
	            trackPath.add(track.get(CP));
	            CP = (CP - 1 + sizeOfTrack) % sizeOfTrack;
	        }
	    }	    
	    return trackPath;
	}
	private ArrayList<Cell> calcSafeZonePath(int ep, int s, Marble m) throws IllegalMovementException {
	    ArrayList<Cell> safeZonePath = new ArrayList<>();
	    ArrayList<Cell> safeZone = getSafeZone(m.getColour());
	  
	    System.out.println("Entry pos: " + ep + " Steps: " + s);
	    
	    int currentSafeZonePosition = ep;

	    for (int i = 1; i <= s; i++) {	        
	        if (currentSafeZonePosition >= safeZone.size()) {	            
	            throw new IllegalMovementException("Steps exceed allowable Safe Zone distance.");
	        } else {	            
	            safeZonePath.add(safeZone.get(currentSafeZonePosition));
	            System.out.println("Safe Zone Path added index: " + currentSafeZonePosition);
	            currentSafeZonePosition++;
	        }
	    }
	    System.out.println("Safe Zone Path: " + safeZonePath);
	    return safeZonePath;
	}

	private int calculateSafeZoneEnd(int cszp, Marble m) {
		ArrayList<Cell> safeZone = getSafeZone(m.getColour()); // get the safe zone cells
	    return (safeZone.size() - 1) - cszp; // steps to the end
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	 
	/*private void validatePath(Marble marble, ArrayList<Cell> path, boolean destroy) throws IllegalMovementException {
		for (int i = 0; i < path.size(); i++) { // loop through the path list 
			Cell cell = path.get(i); // get the cell
			
			ArrayList<Cell> safeZone = getSafeZone(marble.getColour()); // getting the cells for the colour
	        boolean inSafeZone = safeZone.contains(cell); // checking if the current cell in the loop belongs to the safe zone
	        
	        if (inSafeZone == true && destroy == true) { // checking if the marble is in the safezone list above and is trying to destroy
	        	throw new IllegalMovementException("Cannot land or pass marbles in the Safe Zone.");
	        }
	        
	        if (i == path.size() - 1 && cell.getMarble() != null && cell.getMarble().getColour().equals(marble.getColour())) { // handling last cell in the path
	        	throw new IllegalMovementException("Cannot land on the same marble colour.");
	        }
	        
	        if (cell.getMarble() != null) { // handling the either own marble or opponent marble 
	            if (cell.getMarble().getColour().equals(marble.getColour()) || (!destroy && !cell.getMarble().getColour().equals(marble.getColour()))) {
	                throw new IllegalMovementException("Cannot bypass this marble.");
	            }
	        }

		}
	}*/
	
	/*private void validatePath(Marble marble, ArrayList<Cell> path, boolean destroy) throws IllegalMovementException {
	    for (int i = 0; i < path.size(); i++) { // loop through the path list
	        Cell cell = path.get(i); // get the cell
	        
	        ArrayList<Cell> safeZone = getSafeZone(marble.getColour()); // getting the cells for the marble's colour
	        boolean inSafeZone = safeZone.contains(cell); // checking if the current cell in the loop belongs to the safe zone
	        
	        // Check if the marble is in the safe zone and is trying to destroy
	        if (inSafeZone && destroy) {
	            throw new IllegalMovementException("Cannot land or pass marbles in the Safe Zone.");
	        }
	        
	        // Check if we are at the last cell in the path and the marble is of the same color as the marble in the cell
	        if (i == path.size() - 1 && cell.getMarble() != null && cell.getMarble().getColour().equals(marble.getColour())) {
	            throw new IllegalMovementException("Cannot land on the same marble colour.");
	        }
	        
	        // Check for marbles in the path
	        if (cell.getMarble() != null) {
	            // If destroying is allowed, skip path blocking by same-color or opponent marbles
	            if (!destroy) {
	                if (cell.getMarble().getColour().equals(marble.getColour()) || !cell.getMarble().getColour().equals(marble.getColour())) {
	                    throw new IllegalMovementException("Cannot bypass this marble.");
	                }
	            }
	        }
	    }
	}*/
	
	private void validatePath(Marble marble, ArrayList<Cell> path, boolean destroy) throws IllegalMovementException {
	    Cell lastCell = path.get(path.size() - 1);
	    int occupiedMarbles = 0;

	    for (int i = 0; i < path.size() - 1; i++) {
	        Cell cell = path.get(i);

	        if (cell.getMarble() != null) {
	            occupiedMarbles++;

	            // Path Blockage: more than one marble in the way
	            if (occupiedMarbles > 1) {
	                throw new IllegalMovementException("More than one marble blocking the path.");
	            }

	            // Safe Zone Entry: can't enter safe zone if blocked
	            int entryPosition = getEntryPosition(cell.getMarble().getColour());
	            if (entryPosition != -1 && lastCell.getCellType() == CellType.SAFE) {
	                throw new IllegalMovementException("Marble is stationed at its playerï¿½s Safe Zone.");
	            }

	            // Destroy condition: early return
	            if (destroy) {
	                return;
	            }

	            // Base Cell Blockage: base cell blocked by opponent
	            int basePosition = getBasePosition(cell.getMarble().getColour());
	            Cell baseCell = track.get(getBasePosition(gameManager.getActivePlayerColour()));
	            if (baseCell.getMarble() != null &&
	                basePosition != -1 &&
	                !baseCell.getMarble().getColour().equals(marble.getColour())) {

	                if (path.contains(baseCell) || lastCell.equals(baseCell)) {
	                    throw new IllegalMovementException("Path blocked by opponent in Base cell.");
	                }
	            }
	        }
	    }
	} 
	

	
	
	

	
	
	
	
	
	
	
	
	
	
	

	private void move(Marble marble, ArrayList<Cell> fullPath, boolean destroy) throws IllegalDestroyException {

		// first we want to remove the marble from its current cell
		for (Cell c: track) { // for each cell in the track array list
			if (c.getMarble() != null) { // make sure the cell isnt empty
				if (c.getMarble().equals(marble)) { // make sure its the correct marble
					c.setMarble(null); // removing the marble from the cell
				}
			}
		}
		 
		// handling the destroying (special card: king)
		Cell lastCell = fullPath.get(fullPath.size() - 1); // getting the target cell
		if (lastCell.getMarble() != null) { // making sure theres a marble there it can destroy
			if (destroy == true) {
				destroyMarble(lastCell.getMarble()); // destroy the marble using the method
			} else {
				throw new IllegalDestroyException("Cannot destroy marble."); // if not, throw an exception
			}
		}
		lastCell.setMarble(marble); // putting the marble in place of the destroyed one
		
		// part d:
		if (lastCell.isTrap()) { // checking if the target cell is a trap
			destroyMarble(marble); // destroy the marble
			lastCell.setTrap(false); // deactivating the trap
			assignTrapCell();	// assigns a new trap cell	
		}
		
		
	}
	
	/* private void validateSwap(Marble marble1, Marble marble2) throws IllegalSwapException {

		// part a: the two marbles aren't on the track
		int pos1 = findIfOnTrack(marble1); // checking if both marbles are on track using helper method i made previously for the validateSteps method
		int pos2 = findIfOnTrack(marble2);
		
		if(pos1 == -1 || pos2 == -1){ // throw an exception if either one is not on the track
			throw new IllegalSwapException("Both marbles must be on the track.");
		}
		
		// part b: the opponents marble is safe and in its own base cell
		int basePos = getBasePosition(marble2.getColour()); // getting the base position of the second marble
		
		if (basePos != -1) { // ensure the base position is valid
		    Cell baseCell = track.get(basePos); // getting the index of the cell in the array of cells called track		
		    Marble m = baseCell.getMarble(); // m is the marble in the index that we got above
		    if (m != null && m.equals(marble2)) { // checking if the marble equals the marble2, but first making sure its not null so theres no nullpointer exception
		        throw new IllegalSwapException("Can't swap with the opponent's marble.");
		    }
		}

	}*/
	
	/* private void validateSwap(Marble marble1, Marble marble2) throws IllegalSwapException {
	    // Check for null inputs
	    if (marble1 == null || marble2 == null) {
	        throw new IllegalSwapException("Marbles cannot be null.");
	    }

	    // Ensure both marbles are on the track
	    int pos1 = findIfOnTrack(marble1);
	    int pos2 = findIfOnTrack(marble2);
	    if (pos1 == -1 || pos2 == -1) {
	        throw new IllegalSwapException("Both marbles must be on the track.");
	    }

	    // Check if marble1 is in its Base Cell
	    int basePos1 = getBasePosition(marble1.getColour());
	    if (basePos1 != -1) {
	        Cell baseCell1 = track.get(basePos1);
	        Marble m1 = baseCell1.getMarble();
	        if (m1 != null && m1.equals(marble1)) {
	            throw new IllegalSwapException("Cannot swap with a marble in its Base Cell.");
	        }
	    }

	    // Check if marble2 is in its Base Cell
	    int basePos2 = getBasePosition(marble2.getColour());
	    if (basePos2 != -1) {
	        Cell baseCell2 = track.get(basePos2);
	        Marble m2 = baseCell2.getMarble();
	        if (m2 != null && m2.equals(marble2)) {
	            throw new IllegalSwapException("Cannot swap with an opponent's marble in its Base Cell.");
	        }
	    }
	} */
	
	private void validateSwap(Marble marble1, Marble marble2) throws IllegalSwapException {
	    // Check for null inputs
	    if (marble1 == null || marble2 == null) {
	        throw new IllegalSwapException("Marbles cannot be null.");
	    }

	    Marble activeMarble;
	    Marble otherMarble;

	    // Determine which marble belongs to the active player
	    if (marble1.getColour() == gameManager.getActivePlayerColour()) {
	        activeMarble = marble1;
	        otherMarble = marble2;
	    } else {
	        activeMarble = marble2;
	        otherMarble = marble1;
	    }

	    // Check if active player's marble is in its base and the other is on the track
	    int activeBasePos = getBasePosition(gameManager.getActivePlayerColour());
	    if (activeBasePos != -1 && track.get(activeBasePos).getMarble() == activeMarble) {
	        if (getPositionInPath(track, otherMarble) != -1) {
	            return; // swap allowed
	        }
	    }

	    // Ensure both marbles are on the track
	    int pos1 = findIfOnTrack(marble1);
	    int pos2 = findIfOnTrack(marble2);
	    if (pos1 == -1 || pos2 == -1) {
	        throw new IllegalSwapException("Both marbles must be on the track.");
	    }

	    // Check if marble1 is in its Base Cell
	    int basePos1 = getBasePosition(marble1.getColour());
	    if (basePos1 != -1) {
	        Cell baseCell1 = track.get(basePos1);
	        Marble m1 = baseCell1.getMarble();
	        if (m1 != null && m1.equals(marble1)) {
	            throw new IllegalSwapException("Cannot swap with a marble in its Base Cell.");
	        }
	    }

	    // Check if marble2 is in its Base Cell
	    int basePos2 = getBasePosition(marble2.getColour());
	    if (basePos2 != -1) {
	        Cell baseCell2 = track.get(basePos2);
	        Marble m2 = baseCell2.getMarble();
	        if (m2 != null && m2.equals(marble2)) {
	            throw new IllegalSwapException("Cannot swap with an opponent's marble in its Base Cell.");
	        }
	    }
	}



	
 	private void validateDestroy(int positionInPath) throws IllegalDestroyException {
	    if (positionInPath < 0 || positionInPath > 99) {
	        throw new IllegalDestroyException("The marble cannot be destroyed; it is not on the track");
	    }

	    Cell cell = track.get(positionInPath);
	    if (cell.getCellType() == CellType.SAFE) {
	        throw new IllegalDestroyException("The marble cannot be destroyed; it is in base");
	    }
	}
 	
 	private void validateFielding(Cell occupiedBaseCell) throws CannotFieldException { // Needs the getActivePlayerColour() method in Game class
 	    if (occupiedBaseCell.getMarble() != null 
 	        && occupiedBaseCell.getMarble().getColour() == gameManager.getActivePlayerColour()) {
 	        throw new CannotFieldException("Base cell is occupied");
 	    }
 	}
	
	private void validateSaving(int positionInSafeZone, int positionOnTrack) throws InvalidMarbleException {
	    if (positionInSafeZone != -1) {
	        throw new InvalidMarbleException("The marble is already in the Safe Zone");
	    }
	    if (positionOnTrack < 0 || positionOnTrack > 99) {
	        throw new InvalidMarbleException("The marble is not on track");
	    }
	}
	
	/*public void moveBy(Marble marble, int steps, boolean destroy) throws IllegalMovementException, IllegalDestroyException { 
	    ArrayList<Cell> moving = validateSteps(marble, steps);
	    validatePath(marble, moving, destroy);
	    move(marble, moving, destroy);
	} */
	
	public void moveBy(Marble marble, int steps, boolean destroy) throws IllegalMovementException, IllegalDestroyException {
	    ArrayList<Cell> moving = validateSteps(marble, steps); // full path, including target
	    validatePath(marble, moving, destroy);

	    // Destroy marbles in path if King is played
	    if (destroy) {
	        for (int i = 0; i < moving.size() - 1; i++) { // exclude target cell for now
	            Cell cell = moving.get(i);
	            Marble blocking = cell.getMarble();

	            if (blocking != null &&
	                !blocking.getColour().equals(marble.getColour()) &&
	                cell.getCellType() != CellType.SAFE) {

	                destroyMarble(blocking);
	                cell.setMarble(null);
	            }
	        }
	    }

	    move(marble, moving, destroy); // finally perform the move
	}

	
	
	public void swap(Marble marble1, Marble marble2) throws IllegalSwapException {
	    validateSwap(marble1, marble2);

	    int path1 = getPositionInPath(track, marble1);
	    int path2 = getPositionInPath(track, marble2);

	    track.get(path1).setMarble(marble2);
	    track.get(path2).setMarble(marble1);
	}
	
	/*public void destroyMarble(Marble marble) throws IllegalDestroyException {
	    int position = getPositionInPath(track, marble);
	    validateDestroy(position);

	    track.get(position).setMarble(null);
	    gameManager.sendHome(marble);
	}*/
	
	public void destroyMarble(Marble marble) throws IllegalDestroyException {
		if (marble == null) {
	        throw new IllegalDestroyException("null marble can not be destroyed.");
		}
		
	    int position = getPositionInPath(track, marble);
	    validateDestroy(position);
	    
	    for (Cell cell : track) {
	    
	        if (marble.equals(cell.getMarble())) {
	        	if (cell.getCellType() == CellType.BASE) {
	    	        throw new IllegalDestroyException("Cannot destroy marble in BASE cell.");
	    	    }
	            cell.setMarble(null);
	            break;
	        }
	        if (cell.isTrap()) {
	            cell.setTrap(false);
	            assignTrapCell();
	        }
	    }
	    gameManager.sendHome(marble);
	   
	}
	
	/*public void sendToBase(Marble marble) throws CannotFieldException, IllegalDestroyException {

	    Colour activeColour = gameManager.getActivePlayerColour();
	    int basePos = getBasePosition(activeColour);
	    Cell baseCell = track.get(basePos);
	    
	    System.out.println("Active color: " + activeColour);
	    System.out.println("Base position: " + basePos);
	    System.out.println("Base cell before setting marble: " + baseCell.getMarble());
	    System.out.println("Base cell marble colour: " + baseCell.getMarble().getColour());
	    
	    
	    baseCell = track.get(getBasePosition(marble.getColour())); // Initialize the base cell if it's null
	    track.set(basePos, baseCell); // Ensure it gets placed back into the track at the correct position
	    
	    
	    if (baseCell.getMarble() != null && baseCell.getMarble().getColour() == activeColour) {
	        throw new CannotFieldException("Base cell already occupied");
	    }
	    if (baseCell.getMarble() != null) {
	        validateFielding(baseCell);
	    }
	    if (baseCell.getMarble() != null && baseCell.getMarble().getColour() != marble.getColour()) { // checking if it's the opponents marble
	        destroyMarble(baseCell.getMarble());
	    }
	    baseCell.setMarble(marble);
	} */
	
	public void sendToBase(Marble marble) throws CannotFieldException, IllegalDestroyException {

	    Colour activeColour = gameManager.getActivePlayerColour();
	    int basePos = getBasePosition(activeColour);
	    Cell baseCell = track.get(basePos);

	    // Debugging output
	    System.out.println("Active color: " + activeColour);
	    System.out.println("Base position: " + basePos);
	    System.out.println("Base cell before setting marble: " + baseCell.getMarble());

	    // If base cell is occupied by the same player's marble, throw CannotFieldException
	    if (baseCell.getMarble() != null && baseCell.getMarble().getColour() == activeColour) {
	        throw new CannotFieldException("Base cell already occupied by your marble.");
	    }

	    // If the base cell contains an opponent's marble
	    if (baseCell.getMarble() != null && baseCell.getMarble().getColour() != activeColour) {
	        // Validate the fielding (could be specific checks for the move)
	        validateFielding(baseCell);

	        // Destroy the opponent's marble
	        destroyMarble(baseCell.getMarble());
	    }

	    // Place the current marble in the base cell
	    baseCell.setMarble(marble);

	    // Debugging output after the marble is set
	    System.out.println("Base cell after setting marble: " + baseCell.getMarble());
	}


	
	public void sendToSafe(Marble marble) throws InvalidMarbleException {
	    Colour colour = marble.getColour();
	    ArrayList<Cell> safeZone = getSafeZone(colour); // Retrieve Safe Zone cells
	    int safeZonePosition = getPositionInPath(safeZone, marble); // Find marble in Safe Zone
	    int trackPosition = getPositionInPath(track, marble); // Find marble in Track

	    // Validate if the marble is eligible to be sent to Safezone
	    validateSaving(safeZonePosition, trackPosition);

	    // Manually check if Safezone is full
	    if (isSafeZoneFull(safeZone)) {
	        throw new InvalidMarbleException("Safe Zone is full, no unoccupied cell");
	    }

	    // Find first available empty cell and move the marble
	    for (Cell emptyCell : safeZone) {
	        if (emptyCell.getMarble() == null) {
	            emptyCell.setMarble(marble); // Move marble into Safe Zone
	            track.get(trackPosition).setMarble(null); // Remove marble from track
	            return;
	        }
	    }
	}
	// Helper method to check if all cells in Safezone are occupied
	private boolean isSafeZoneFull(ArrayList<Cell> safeZoneCells) {
	    for (Cell cell : safeZoneCells) {
	        if (cell.getMarble() == null) { // If any cell is empty, Safe Zone is NOT full
	            return false;
	        }
	    }
	    return true; // All cells are occupied
	}
	
	public ArrayList<Marble> getActionableMarbles() {
	    ArrayList<Marble> actionableMarbles = new ArrayList<>();

	    for (Cell cell : track) {
	        if (cell.getMarble() != null) {
	            actionableMarbles.add(cell.getMarble());
	        }
	    }

	    for (SafeZone safezone : safeZones) {
	        if (safezone.getColour() == gameManager.getActivePlayerColour()) {
	            for (Cell cell : safezone.getCells()) {
	                if (cell.getMarble() != null) {
	                    actionableMarbles.add(cell.getMarble());
	                }
	            }
	        }
	    }

	    return actionableMarbles;
	}

}