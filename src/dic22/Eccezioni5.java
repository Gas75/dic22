package dic22;

class Rethrow {
	
	public static void generaEccezione() { // l'eccezione viene "rigenerata" dal throw
		int num[] = {4, 8, 16, 32, 64, 128, 256, 512};
		int den[] = {2, 0,  4,  4,  0,   8};
		
		for (int i = 0; i < num.length; i++) {
			
			try {
				System.out.println(num[i] + "/" + den[i] + "=" + (num[i]/den[i]));
			}
			catch (ArithmeticException exc) {
				System.out.println("Non puoi dividere " + num[i] + " per zero!");
			}
			catch (ArrayIndexOutOfBoundsException exc) {
				System.out.println("Denominatore inesistente");
				throw exc; // rilancio l'eccezione... al metodo caller, uscendo giocoforza dal ciclo for!
				// essendo in un catch, sono fuori da un try: l'eccezione viaggia verso il caller del metodo
			}
			
		}
		
	}
	
}

public class Eccezioni5 {

	public static void main(String[] args) {
		
		try {
			Rethrow.generaEccezione(); // so che rigo 19 ha un throw, la chiamata al metodo deve stare in un try
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Programma terminato");
		}
		
	}

}
