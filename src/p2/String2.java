package p2;

public class String2 implements Editable {
	private String mainString;
	
	//Konstruktor
	public String2(String s) {
		mainString = s;
		
	}

	@Override
	public void addPrefix(String s) {
		// TODO Auto-generated method stub
		mainString = s + mainString;

	}

	@Override
	public void addPostfix(String s) {
		// TODO Auto-generated method stub
		mainString = mainString + s;
		

	}

	public String toString() {
		return mainString;
	}
	
	
}
