package h1;

public class Grid {

	//Objektattribute
	private Cell[][] gridArray;

	//Getter und Setter
	public Cell[][] getGridArray() {
		return gridArray;
	}

	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
	
	//Konstruktor
	public Grid(Cell[] cells, int gridRows, int gridCols) {
		this.gridArray = new Cell [gridRows][gridCols];
		for(int i = 0; i<gridRows; i++) {
			for(int j = 0; j<gridCols; j++) {
				this.gridArray[i][j] = new Cell(i,j);
			}
		}
		
		for(int i = 0; i<gridRows; i++) {
			for(int j = 0; j<gridCols; j++) {
				for(Cell cell: cells) {
					if (cell.getIndexRow()==i && cell.getIndexCol()==j) {
						this.gridArray[i][j]= new Cell(i,j,true);
					}
				}
				
			}
		}
	    //countLivingNeighbors(this.gridArray);
			

			
	}
	
	//Methoden 
	
	public void computeNextGen() {
	 //Cell[][] gridArray2 = Grid()
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
