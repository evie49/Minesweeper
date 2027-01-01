import java.util.ArrayList;

// 10 by 10, 10 bombs
// 18 by 18, 40 bombs
// 24 by 24, 99 bombs

public class Board {
	
	private int dimensions;
	private Tile[][] gameboard;
	private ArrayList<int[]> bomblocation = new ArrayList<>();
	
	Board() {
		dimensions = 18;
		gameboard = new Tile[18][18];
		setup();
	}
	
	public int reveal(int x, int y) {
		gameboard[x][y].setShown(true);
		return gameboard[x][y].getNumber();
	}
	
	public boolean getFlagTile(int x, int y) {
		return gameboard[x][y].getFlagged();
	}
	
	public void setFlagTile(int x, int y) {
		gameboard[x][y].setFlagged(!gameboard[x][y].getFlagged());
	}
	
	
	public void setup() { // no bombs or numbers, modify later with lev
		
			for (int i = 0; i < dimensions; i++) { // x
				for (int j = 0; j < dimensions; j++) { // y
					gameboard[i][j] = new Tile(i,j);
				}
			}
	}
	
	// setting up bombs
	public void populate(int x, int y) {
		int k = 40;
		int[] initcoords = {x, y}; 
		while (bomblocation.size()<=k) {
			int[] bcoord = {(int)(Math.random()*10 + 1),(int)(Math.random()*10 + 1)};
			while (bomblocation.contains(bcoord)||initcoords.equals(bcoord)) {
				bcoord[0] = (int)(Math.random()*10 + 1);
			}
			bomblocation.add(bcoord);
			gameboard[bcoord[0]][bcoord[1]].setBombStat(true);
			gameboard[bcoord[0]][bcoord[1]].setNumber(9); 
		}
		assignNum();
	}
	
	public void assignNum() {
		for (int i = 0; i < dimensions; i++) {
			for (int j = 0; j < dimensions; j++) {
				if (!gameboard[i][j].getBombStat()) {
					if (i-1 < 0||i+1 >= dimensions||j+1 >= dimensions||j-1 < 0) { // seeing all the edges
						gameboard[i][j].setNumber(edgeCalc(i,j));
					}
					else { // general check 8
						gameboard[i][j].setNumber(genCalc(i,j));
					}
				}
			}
		}
	}

	// helper method for assignNum
	public int edgeCalc(int i, int j) {
		int bombCt = 0;
		if (i-1 >= 0) {
			if (gameboard[i-1][j].getBombStat()) {
				bombCt += 1;
			}
			if (j-1 >=0) {
				if (gameboard[i-1][j-1].getBombStat()) {
					bombCt += 1;
				}
			}
			if (j+1 < dimensions) {
				if (gameboard[i-1][j+1].getBombStat()) {
					bombCt += 1;
				}
			}
		}
		if (i+1 < dimensions) {
			if (gameboard[i+1][j].getBombStat()) {
				bombCt += 1;
			}
			if (j-1 >= 0) {
				if (gameboard[i+1][j-1].getBombStat()) {
					bombCt += 1;
				}
			}
			if (j+1 < dimensions) {
				if (gameboard[i+1][j+1].getBombStat()) {
					bombCt += 1;
				}
			}
			if (j-1 >= 0) {
				if (gameboard[i][j-1].getBombStat()) {
					bombCt += 1;
				}
			}
			if (j+1 < dimensions) {
				if (gameboard[i][j+1].getBombStat()) {
					bombCt += 1;
				}
			}
		}
		return bombCt;
	}
	
	// TODO write more efficiently
	// helper method for assignNum
	public int genCalc(int i, int j) {
		int bombCt = 0;
		
		if (gameboard[i-1][j].getBombStat()) { 
			bombCt += 1;
		}
		if (gameboard[i-1][j-1].getBombStat()) { 
			bombCt += 1;
		}
		if (gameboard[i-1][j+1].getBombStat()) {
			bombCt += 1;
		}
		if (gameboard[i][j-1].getBombStat()) {
			bombCt += 1;
		}
		if (gameboard[i][j+1].getBombStat()) {
			bombCt += 1;
		}
		if (gameboard[i+1][j].getBombStat()) { 
			bombCt += 1;
		}
		if (gameboard[i+1][j-1].getBombStat()) { 
			bombCt += 1;
		}
		if (gameboard[i+1][j+1].getBombStat()) {
			bombCt += 1;
		}
		return bombCt;
	}
	
	
	
}