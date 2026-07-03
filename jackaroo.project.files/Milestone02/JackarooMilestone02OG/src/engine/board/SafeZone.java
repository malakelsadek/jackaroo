package engine.board;

import java.util.ArrayList;

import model.Colour;

public class SafeZone {

	final private Colour colour;
	final private ArrayList<Cell> cells;

	public Colour getColour() {
		return colour;
	}

	public ArrayList<Cell> getCells() {
		return cells;
	}

	public SafeZone(Colour colour) {
		this.colour = colour;
		cells = new ArrayList<Cell>();
		for (int i = 0; i < 4; i++) {
			cells.add(new Cell(CellType.SAFE));
		}

	}
	
	// milestone02 methods
	public boolean isFull() { 
	    // Checks whether all Safe Zone Cells are occupied
	    for (Cell cell : cells) { 
	        // Return false if any cell is empty
	        if (cell.getMarble() == null) { 
	            return false;
	        }
	    }
	    return true;
	}

}
