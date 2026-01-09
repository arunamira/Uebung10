package p1;

public class P1_main { public static void main(String[] args) {
	
	
	

	
}


//Methode

public static Betrag summe(Betrag a, Betrag b) {
	Betrag Summe = new Betrag(a.getEuro() + b.getEuro(), a.getCent() + b.getCent());
	
	return Summe;
	
	
}
}
