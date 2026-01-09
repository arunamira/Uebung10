package h2;

public class Spielstein {
	
	//Objektattribute
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;
	
	//Getter und Setter
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	public Spielbrett getBrett() {
		return brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	
	//Konstruktor
	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		setCurrentRow(indexRow);
		setCurrentCol(indexCol);
		setBrett(brett);
	}
	
	//Methoden
	private boolean movesOut() {
		if( brett.getBrett()[currentRow][currentCol].getDirection() == 'U') {
			if(currentRow-1<0) {
				return true;
			}	
		} else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'D'){
			if(currentRow+1>=brett.getDim()) {
				return true;
			}
		} else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'R') {
			if(currentCol+1>=brett.getDim()) { 
				return true;
			}
		} else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'L') {
			if(currentCol-1<0) { 
				return true;
			}
		}	
		return false;
	}
	
	
	public void go(int n) {
		
		for(int i = 1; i<=n; i++) {
			if (brett.getBrett()[currentRow][currentCol].isBoese()) {
				break;
			}
			if( brett.getBrett()[currentRow][currentCol].getDirection() == 'U') {
				if(movesOut()) { break; }
				setCurrentRow(currentRow-1);	
			} else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'D'){
				if(movesOut()) { break; }
				setCurrentRow(currentRow+1);
			} else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'R') {
				if(movesOut()) { break; }
				setCurrentCol(currentCol+1);
			} else if (brett.getBrett()[currentRow][currentCol].getDirection() == 'L') {
				if(movesOut()) { break; }
				setCurrentCol(currentCol-1);
			}
			
			
		}
		
	}

}
