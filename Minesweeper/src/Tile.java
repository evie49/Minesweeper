
public class Tile {
	
	private boolean bombStat;
	private boolean flagged;
	private boolean shown;
	private int number;
	private int xcoord;
	private int ycoord;
	
	// Default constructor if no params passed
	Tile() {
		bombStat = false;
		flagged = false;
		shown = false;
		number = 0;
	}
	
	Tile(boolean bombStat, int xcoord, int ycoord) {
		this.bombStat = bombStat;
		flagged = false;
		shown = false;
		this.xcoord = xcoord;
		this.ycoord = ycoord; 
	}
	
	public void setNumber(int number) {
		this.number = number; 
	}
	
	
	// accessor methods
	
	/**
	 * Gets information on whether a Tile has a bomb
	 * @return boolean true bombStat true if Tile object has a bomb
	 */
	public boolean getBombStat() {
		return bombStat;
	}
	
	/**
	 * Gets information on whether the Tile has been flagged
	 * @return boolean true if the Tile has been flagged
	 */
	public boolean getFlagged() {
		return flagged;
	}
	
	/**
	 * Gets information on whether the Tile has been clicked or not
	 * @return boolean true if it has been clicked and shown
	 */
	public boolean getShown() {
		return shown;
	}
	
	/**
	 * Gets information on the number of bombs touching corners and sides of a Tile
	 * @return the number of bombs touching the Tile
	 */
	public int getNumber() {
		return number; 
	}

}
