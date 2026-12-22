package dic22;

public class DivisioneRadice {
	
	public static double div(int a, int b) throws Exception { // throws autorizza il metodo a lanciare eccezioni, senza che si verifichi un problema in esecuzione
		
		if (b == 0) { // b è il denominatore
			throw new Exception("Impossibile dividere per zero!"); // Java salta a cercare il catch adeguato (sono fuori da un try), come se ci fosse un return, che però in questo metodo deve essere double
		}
		
		if (a*b < 0) { // l'argomento di una radice di ordine pari (quindi anche quadrata) deve essere positivo
			throw new Exception("Impossibile estrarre una radice quadrata reale da un numero negativo!"); // Java salta a cercare il catch...
		}
		
		return Math.sqrt(a/b);
		
	}
	
}