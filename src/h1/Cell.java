package h1;

public class Cell {
	
	//Objektattribute
	private int indexRow;
	private int indexCol;
	private boolean alive = false;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;
	
	
	//Getter und Setter:
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	
	//Konstruktoren 
	
	public Cell(int indexRow, int indexCol, boolean alive) {
		setIndexRow(indexRow);
		setIndexCol(indexCol);
		setAlive(alive);
	}
	
	public Cell(int indexRow, int indexCol) {
		setIndexRow(indexRow);
		setIndexCol(indexCol);
		
	}
	
	//Methoden 
	public void countLivingNeighbors(Cell[][] gridArray) {
		
	}
	
	private void decideNextStatus() {
		if (alive) {
			if (numLivingNeighbors == 2 || numLivingNeighbors == 3) {	
				setAliveNextGen(true);
			} else {setAliveNextGen(false);}
		} else { 
			if(numLivingNeighbors == 3) {
				setAliveNextGen(true);
			} else { setAliveNextGen(false);}
		}
		
	}

}
