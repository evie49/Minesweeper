import java.util.ArrayList;

// 10 by 10, 10 bombs
// 18 by 18, 40 bombs
// 24 by 24, 99 bombs

public class Board {
	
	private int dimensions;
	private Tile[][] gameboard;
	private ArrayList<int[]> bomblocation = new ArrayList<>();

	
	Board(int dimensions) {
		this.dimensions = dimensions;
		gameboard = new Tile[dimensions][dimensions]; 
	}
	
	public void numberSetup() {
		int numberCt = 0;
		for (int i = 0; i <= dimensions; i++) {
			for (int j = 0; j <= dimensions; j++) {
				numberCt = 0;
				// find number of bombs touching then call .setNumber from Tile class
			}
		}
	}
	
	public void boardsetup() { // does not include number
		int[] loc = new int[2];
		for (int i = 0; i <= dimensions; i++) { // x
			for (int j = 0; j <= dimensions; j++) { // y
				loc[0] = i;
				loc[1] = j;
				if (bomblocation.contains(loc)) {
					gameboard[i][j] = new Tile(true, i, j);
				}
				else {
					gameboard[i][j] = new Tile(false, i, j);
				}
			}
		}
	}
	
	public void setbombloc() throws Exception {
		try {
			int k = 99;
			if (dimensions <=10) {
				k = 10;
			}
			else if (dimensions <= 18) {
				k = 40;
			}
			while (bomblocation.size()<=k) {
				int[] bcoord = {(int)(Math.random()*10 + 1),(int)(Math.random()*10 + 1)};
				while (bomblocation.contains(bcoord)) {
					bcoord[0] = (int)(Math.random()*10 + 1);
				}
				bomblocation.add(bcoord);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}